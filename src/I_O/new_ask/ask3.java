package I_O.new_ask;

import java.io.*;
import java.nio.file.*;

public class ask3 {

    public static void appendByte(Path path, int value, int times)
            throws IOException {

        if (value < 0 || value > 255 || times < 0) {
            throw new IllegalArgumentException("Invalid parameters");
        }

        ask2.createFile(path);

        try (OutputStream out = new FileOutputStream(path.toFile(), true)) {
            for (int i = 0; i < times; i++) {
                out.write(value);
            }
        }
    }

    public static boolean areEqual(Path path1, Path path2)
            throws IOException {

        try (BufferedInputStream in1 = new BufferedInputStream(
                Files.newInputStream(path1));
             BufferedInputStream in2 = new BufferedInputStream(
                     Files.newInputStream(path2))) {

            int val1, val2;

            while (true) {
                val1 = in1.read();
                val2 = in2.read();

                if (val1 != val2) {
                    return false;
                }

                if (val1 == -1) {
                    return true;
                }
            }
        }
    }

    public static void main(String[] args) throws IOException {

        Path path1 = Path.of("src/I_O/file2/a.bin");
        Path path2 = Path.of("src/I_O/file2/b.bin");

        ask2.createFile(path1);
        ask2.createFile(path2);

        try (OutputStream out1 = Files.newOutputStream(path1);
             OutputStream out2 = Files.newOutputStream(path2)) {

            out1.write(1);
            out1.write(2);

            out2.write(1);
            out2.write(3);
        }

        System.out.println(areEqual(path1, path2)); // false
    }
}