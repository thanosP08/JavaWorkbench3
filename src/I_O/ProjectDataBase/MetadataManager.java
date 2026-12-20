package I_O.ProjectDataBase;


import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MetadataManager {

    /** Defines a table column and its data type. */
    record Column(String name, DataType type) {}

    /** Stores the table count and the next available metadata offset. */
    record Header(int tableCount, long nextOffset) {}

    /** Defines the structure of a database table. */
    record TableSchema(String tableName, List<Column> columns) {}

    /** Supported database data types. */
    public enum DataType {
        INT, LONG, DOUBLE, BOOLEAN, STRING
    }
    public static void initializeHeader(RandomAccessFile raf) throws IOException {
        if (raf.length() == 0) {
            raf.seek(0);
            raf.writeInt(0);
            raf.writeLong(12L);
        }
    }
    public static Header readHeader(RandomAccessFile raf) throws IOException{
        raf.seek(0);
        if (raf.length() <12) {
            throw new IOException("Not enough bytes");
        }
        raf.seek(0);
        int tableCount = raf.readInt();
        if (tableCount <0) {
            throw new IOException("!(tableCount <0)");
        }
        long nextOffset = raf.readLong();
        if (nextOffset < 12) {
            throw new IOException("!(nextOffset < 12)");
        }
        if (nextOffset > raf.length()) {
            throw new IOException("!(nextOffset > raf.length())");
        }
        return new Header(tableCount, nextOffset);
    }

    private static void writeSchema(RandomAccessFile raf,
                                   String tableName, List<Column> columns) throws IOException {
        if (columns == null || columns.isEmpty()) {
            throw new IllegalArgumentException("Table must contain at least one column");
        }
        raf.writeUTF(tableName);
        raf.writeInt(columns.size());
        for (Column column : columns) {
            raf.writeUTF(column.name());
            raf.writeUTF(column.type().name());
        }
    }
    public static void appendSchema(RandomAccessFile raf,
                                    String tableName,
                                    List<Column> columns,
                                    Map<String, Long> schemaIndex) throws IOException {
        if (schemaIndex.containsKey(tableName)) {
            throw new IllegalArgumentException("Table already exists");
        }
        initializeHeader(raf);
        // Ανάγνωση header
        Header header = readHeader(raf);

        // Εγγραφή νέου schema
        raf.seek(header.nextOffset);
        writeSchema(raf, tableName, columns);

        long newOffset = raf.getFilePointer();

        // Ενημέρωση header
        raf.seek(0);
        raf.writeInt(header.tableCount + 1);
        raf.writeLong(newOffset);

        // Ενημέρωση index
        schemaIndex.put(tableName, header.nextOffset);
    }


    public static TableSchema readSchema(RandomAccessFile raf) throws IOException{
        String name = raf.readUTF();
        int columnsSize = raf.readInt();
        if (columnsSize <= 0) {
            throw new IOException("!(tableSize < 0)");
        }
        List<Column> columns = new ArrayList<>();

        for (int i = 0; i < columnsSize; i++) {
            String columnName = raf.readUTF();
            DataType type = DataType.valueOf(raf.readUTF());

            columns.add(new Column(columnName, type));
        }
        return new TableSchema(name, columns);
    }
    public static Map<String, Long> loadSchemaIndex(RandomAccessFile raf)
            throws IOException {
        Map<String, Long> map = new HashMap<>();
        Header header = readHeader(raf);
        for (int i = 0; i < header.tableCount(); i++) {
            long position = raf.getFilePointer();
            if (position >= header.nextOffset()) {
                throw new IOException("Invalid schema offset: " + position);
            }
            TableSchema table = readSchema(raf);
            if (raf.getFilePointer() > header.nextOffset()) {
                throw new IOException("Schema exceeds metadata boundary");
            }
            if (map.containsKey(table.tableName())) {
                throw new IOException("Duplicate table name: " + table.tableName());
            }
            map.put(table.tableName(), position);
        }
        if (raf.getFilePointer() != header.nextOffset()) {
            throw new IOException("Invalid metadata boundary");
        }
        return map;
    }


    public static void main(String[] args) throws IOException {

        Path path = Path.of("src/I_O/ProjectDataBase/files/ModeA/metadata.bin");

        List<Column> students = List.of(
                new Column("id", DataType.INT),
                new Column("name", DataType.STRING)
        );

        List<Column> products = List.of(
                new Column("id", DataType.INT),
                new Column("price", DataType.DOUBLE),
                new Column("available", DataType.BOOLEAN)
        );

        // TEST 1: Αποθήκευση
        try (RandomAccessFile raf = new RandomAccessFile(path.toFile(), "rw")) {

            initializeHeader(raf);

            Map<String, Long> index = loadSchemaIndex(raf);

            if (!index.containsKey("students")) {
                appendSchema(raf, "students", students, index);
            }

            if (!index.containsKey("products")) {
                appendSchema(raf, "products", products, index);
            }

            System.out.println("Saved index: " + index);
            System.out.println("Header: " + readHeader(raf));
        }

        // TEST 2: Επαναφόρτωση
        try (RandomAccessFile raf = new RandomAccessFile(path.toFile(), "rw")) {

            Map<String, Long> index = loadSchemaIndex(raf);
            System.out.println("Loaded index: " + index);

            // TEST 3: Απευθείας προσπέλαση
            raf.seek(index.get("products"));

            TableSchema schema = readSchema(raf);

            if (!schema.equals(new TableSchema("products", products))) {
                throw new AssertionError("Invalid schema");
            }

            System.out.println("Loaded schema: " + schema);

            // TEST 4: Διπλότυπος πίνακας
            try {
                appendSchema(raf, "students", students, index);
                throw new AssertionError("Duplicate table accepted!");

            } catch (IllegalArgumentException e) {
                System.out.println("Duplicate rejected: " + e.getMessage());
            }

            System.out.println("All tests passed!");
        }
    }
}
