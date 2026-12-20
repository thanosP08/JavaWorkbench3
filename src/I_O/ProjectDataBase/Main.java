package I_O.ProjectDataBase;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {

        Path path = Path.of("src/I_O/ProjectDataBase/files/ModeA/students_test.bin");

        MetadataManager.TableSchema schema = new MetadataManager.TableSchema(
                "students",
                List.of(
                        new MetadataManager.Column("id", MetadataManager.DataType.STRING),
                        new MetadataManager.Column("name", MetadataManager.DataType.STRING),
                        new MetadataManager.Column("age", MetadataManager.DataType.INT),
                        new MetadataManager.Column("grade", MetadataManager.DataType.DOUBLE)
                )
        );

        List<Object> student1 = List.of("S1", "Alex", 20, 8.5);
        List<Object> student2 = List.of("S2", "Maria", 21, 9.2);
        List<Object> student3 = List.of("S3", "John", 19, 7.8);

        // TEST 1: Αποθήκευση
        try (RandomAccessFile raf = new RandomAccessFile(path.toFile(), "rw")) {

            raf.setLength(0);

            Map<Object, Long> index = new HashMap<>();

            RowFileManager.appendRow(raf, schema, student1, index);
            RowFileManager.appendRow(raf, schema, student2, index);
            RowFileManager.appendRow(raf, schema, student3, index);

            System.out.println("Saved index: " + index);
            System.out.println("Header: " + RowFileManager.readHeader(raf));

            // TEST 2: Διπλότυπο ID
            try {
                RowFileManager.appendRow(raf, schema, student1, index);
                throw new AssertionError("Duplicate ID accepted!");
            } catch (IllegalArgumentException e) {
                System.out.println("Duplicate rejected: " + e.getMessage());
            }
        }

        // TEST 3: Επαναφόρτωση και αναζήτηση
        try (RandomAccessFile raf = new RandomAccessFile(path.toFile(), "r")) {

            Map<Object, Long> index = RowFileManager.loadRowIndex(raf, schema);

            System.out.println("Loaded index: " + index);

            List<Object> indexed =
                    RowFileManager.findByIdIndexed(raf, schema, index, "S2");

            List<Object> linear =
                    RowFileManager.findByIdLinear(raf, schema, "S2");

            System.out.println("Indexed search: " + indexed);
            System.out.println("Linear search: " + linear);

            if (!student2.equals(indexed) || !student2.equals(linear)) {
                throw new AssertionError("Search failed!");
            }

            // TEST 4: Ανύπαρκτο ID
            if (RowFileManager.findByIdIndexed(raf, schema, index, "S99") != null
                    || RowFileManager.findByIdLinear(raf, schema, "S99") != null) {
                throw new AssertionError("Unexpected row found!");
            }

            System.out.println("All tests passed!");
        }
    }
}