package I_O.ProjectDataBase;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.*;

public class RowFileManager {

    private record RowFrame(Object id, long offset, long nextOffset) {}

    private static int modifiedUtfSize(String text) {
        int length = 0;

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);

            if (c >= 1 && c <= 0x7F) {
                length += 1;
            } else if (c <= 0x7FF) {
                length += 2;
            } else {
                length += 3;
            }

            if (length > 65535) {
                throw new IllegalArgumentException("String exceeds UTF limit");
            }
        }

        return length + 2;
    }

    public static int validateAndMeasureRow(MetadataManager.TableSchema schema, List<Object> values){
        if (schema.columns().size() != values.size()){
            throw new IllegalArgumentException("Column count and value count do not match");
        }
        int size =0;
        for (int i = 0; i < values.size(); i++) {

            Object value = values.get(i);

            int fieldSize = switch (schema.columns().get(i).type()) {
                case INT -> value instanceof Integer ? 4 : -1;
                case LONG -> value instanceof Long ? 8 : -1;
                case DOUBLE -> value instanceof Double ? 8 : -1;
                case BOOLEAN -> value instanceof Boolean ? 1 : -1;
                case STRING -> value instanceof String text ? modifiedUtfSize(text) : -1;
            };

            if (fieldSize == -1) {
                throw new IllegalArgumentException("Invalid type at column: " + i);
            }

            size = Math.addExact(size, fieldSize);
        }
        return size;
    }

    public static long writeFramedRow(
            RandomAccessFile raf, MetadataManager.TableSchema schema, List<Object> values) throws IOException {
        long offset = raf.getFilePointer();
        int size =validateAndMeasureRow(schema, values);
        raf.writeInt(size);
        for (int i = 0; i < values.size(); i++) {
            Object value = values.get(i);
            switch (schema.columns().get(i).type()) {
                case INT -> raf.writeInt((Integer) value);
                case LONG -> raf.writeLong((Long) value);
                case DOUBLE -> raf.writeDouble((Double) value);
                case BOOLEAN -> raf.writeBoolean((Boolean) value);
                case STRING -> raf.writeUTF((String) value);
            }
        }
        return offset;
    }

    record RowHeader(long rowCount, long nextOffset) {}

    public static void initializeHeader(RandomAccessFile raf) throws IOException {
        if (raf.length() == 0) {
            raf.seek(0);
            raf.writeLong(0L);
            raf.writeLong(16L);
        }
    }

    public static RowHeader readHeader(RandomAccessFile raf) throws IOException {
        if (raf.length() < 16) {
            throw new IOException("Incomplete row header");
        }

        raf.seek(0);

        long rowCount = raf.readLong();
        if (rowCount < 0) {
            throw new IOException("Invalid row count: " + rowCount);
        }

        long nextOffset = raf.readLong();
        if (nextOffset < 16 || nextOffset > raf.length()) {
            throw new IOException("Invalid next offset: " + nextOffset);
        }

        return new RowHeader(rowCount, nextOffset);
    }


    public static List<Object> readFramedRow(RandomAccessFile raf,
                                             MetadataManager.TableSchema schema)
            throws IOException {
        List<Object> values = new ArrayList<>();
        int size = raf.readInt();
        long startOffset = raf.getFilePointer();

        if (size <= 0 || size > raf.length() - startOffset) {
            throw new IOException("Invalid row size: " + size);
        }
        for (int i=0;schema.columns().size()>i;i++) {
            switch (schema.columns().get(i).type()) {
                case INT -> values.add(raf.readInt());
                case LONG -> values.add(raf.readLong());
                case DOUBLE -> values.add(raf.readDouble());
                case BOOLEAN -> values.add(raf.readBoolean());
                case STRING -> values.add(raf.readUTF());
            }
        }
        if (raf.getFilePointer() - startOffset != size) {
            throw new IOException("Row size mismatch");
        }
        return values;
    }

    public static long appendRow(
            RandomAccessFile raf,
            MetadataManager.TableSchema schema,
            List<Object> values,
            Map<Object, Long> rowIndex) throws IOException {
        if (values.isEmpty()) {
            throw new IllegalArgumentException("Row cannot be empty");
        }
        Object id = values.getFirst();
        initializeHeader(raf);
        RowHeader header = readHeader(raf);
        if (rowIndex.containsKey(id)) {
            throw new IllegalArgumentException("Duplicate row ID: " + id);
        }
        raf.seek(header.nextOffset());
        long offset = writeFramedRow(raf, schema, values);
        long nextOffset = raf.getFilePointer();
        raf.seek(0);
        raf.writeLong(header.rowCount() + 1);
        raf.writeLong(nextOffset);
        rowIndex.put(id, offset);
        return offset;
    }

    public static Map<Object, Long> loadRowIndex(
            RandomAccessFile raf,
            MetadataManager.TableSchema schema) throws IOException {
        Map<Object, Long> rowIndex = new HashMap<>();
        initializeHeader(raf);
        RowHeader header = readHeader(raf);
        if (schema.columns().isEmpty()) {
            throw new IllegalArgumentException("Schema contains no columns");
        }
        MetadataManager.DataType idType = schema.columns().getFirst().type();
        raf.seek(16);
        for (long i = 0; i < header.rowCount(); i++) {
            RowFrame frame = readFrameKey(raf, idType, header.nextOffset());
            if (rowIndex.containsKey(frame.id())) {
                throw new IOException("Duplicate row ID: " + frame.id());
            }
            rowIndex.put(frame.id(), frame.offset());
        }
        if (raf.getFilePointer() != header.nextOffset()) {
            throw new IOException("Invalid row file boundary");
        }
        return rowIndex;
    }

    public static List<Object> findByIdIndexed(
            RandomAccessFile raf,
            MetadataManager.TableSchema schema,
            Map<Object, Long> rowIndex,
            Object id) throws IOException {

        Long offset = rowIndex.get(id);
        if (offset == null) {
            return null;
        }
        RowHeader header = readHeader(raf);
        if (offset < 16 || offset > header.nextOffset() - Integer.BYTES) {
            throw new IOException("Invalid row offset: " + offset);
        }
        raf.seek(offset);
        int size = raf.readInt();
        if (size <= 0 || size > header.nextOffset() - raf.getFilePointer()) {
            throw new IOException("Invalid row size: " + size);
        }
        raf.seek(offset);
        List<Object> values = readFramedRow(raf, schema);
        if (values.isEmpty() || !Objects.equals(values.getFirst(), id)) {
            throw new IOException("Row index mismatch for ID: " + id);
        }
        return values;
    }

    public static List<Object> findByIdLinear(
            RandomAccessFile raf, MetadataManager.TableSchema schema, Object id) throws IOException {
        RowHeader header = readHeader(raf);
        if (schema.columns().isEmpty()) {
            throw new IllegalArgumentException("Schema contains no columns");
        }
        MetadataManager.DataType idType = schema.columns().getFirst().type();
        raf.seek(16);
        for (long i = 0; i < header.rowCount(); i++) {
            RowFrame frame = readFrameKey(raf, idType, header.nextOffset());
            if (frame.id().equals(id)) {
                raf.seek(frame.offset());
                return readFramedRow(raf, schema);
            }
        }
        if (raf.getFilePointer() != header.nextOffset()) {
            throw new IOException("Invalid row file boundary");
        }
        return null;
    }
    private static RowFrame readFrameKey(
            RandomAccessFile raf,
            MetadataManager.DataType idType,
            long fileEnd) throws IOException {

        long offset = raf.getFilePointer();

        if (fileEnd - offset < Integer.BYTES) {
            throw new IOException("Incomplete row size");
        }

        int size = raf.readInt();
        long startOffset = raf.getFilePointer();

        int minIdSize = switch (idType) {
            case INT -> 4;
            case LONG, DOUBLE -> 8;
            case BOOLEAN -> 1;
            case STRING -> 2;
        };

        if (size < minIdSize || size > fileEnd - startOffset) {
            throw new IOException("Invalid row size: " + size);
        }

        if (idType == MetadataManager.DataType.STRING) {
            int utfLength = raf.readUnsignedShort();

            if (utfLength > size - 2) {
                throw new IOException("String ID exceeds row boundary");
            }

            raf.seek(startOffset);
        }

        Object id = switch (idType) {
            case INT -> raf.readInt();
            case LONG -> raf.readLong();
            case DOUBLE -> raf.readDouble();
            case BOOLEAN -> raf.readBoolean();
            case STRING -> raf.readUTF();
        };

        long nextOffset = startOffset + size;
        raf.seek(nextOffset);

        return new RowFrame(id, offset, nextOffset);
    }

}