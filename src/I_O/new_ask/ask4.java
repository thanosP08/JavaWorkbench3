package I_O.new_ask;

import java.io.*;
import java.nio.file.*;

public class ask4 {

    public static void compress(Path source, Path destination)
            throws IOException {

        checkPaths(source, destination);
        ask2.createFile(destination);

        try (BufferedInputStream in = new BufferedInputStream(
                new FileInputStream(source.toFile()));
             BufferedOutputStream out = new BufferedOutputStream(
                     new FileOutputStream(destination.toFile()))) {

            int previous = in.read();

            if (previous == -1) {
                return;
            }

            int count = 1;
            int current;

            while ((current = in.read()) != -1) {

                if (current == previous && count < 255) {
                    count++;
                } else {
                    out.write(count);
                    out.write(previous);

                    previous = current;
                    count = 1;
                }
            }

            out.write(count);
            out.write(previous);
        }
    }

    public static void decompress(Path source, Path destination)
            throws IOException {

        checkPaths(source, destination);
        ask2.createFile(destination);

        try (BufferedInputStream in = new BufferedInputStream(
                new FileInputStream(source.toFile()));
             BufferedOutputStream out = new BufferedOutputStream(
                     new FileOutputStream(destination.toFile()))) {

            int count;
            int value;

            while ((count = in.read()) != -1) {

                value = in.read();

                if (value == -1 || count == 0) {
                    throw new IOException("Invalid compressed file");
                }

                for (int i = 0; i < count; i++) {
                    out.write(value);
                }
            }
        }
    }

    private static void checkPaths(Path source, Path destination)
            throws IOException {

        if (!Files.isRegularFile(source)) {
            throw new IOException("Invalid source file");
        }

        if (source.toFile().getCanonicalPath().equals(
                destination.toFile().getCanonicalPath())) {
            throw new IOException("Source and destination are the same");
        }
    }

    public static void printFile(Path path) throws IOException {

        try (BufferedInputStream in = new BufferedInputStream(
                new FileInputStream(path.toFile()))) {

            int value;

            while ((value = in.read()) != -1) {
                System.out.print(value + " ");
            }

            System.out.println();
        }
    }

    public static void main(String[] args) throws IOException {

        Path source = Path.of("src/I_O/file2/ask4.bin");
        Path compressed = Path.of("src/I_O/file2/compressed.bin");
        Path decompressed = Path.of("src/I_O/file2/decompressed.bin");

        ask2.createFile(source);

        try (BufferedOutputStream out = new BufferedOutputStream(
                new FileOutputStream(source.toFile()))) {

            for (int i = 0; i < 5; i++) {
                out.write(1);
            }

            for (int i = 0; i < 3; i++) {
                out.write(4);
            }

            for (int i = 0; i < 7; i++) {
                out.write(6);
            }

            out.write(1);
        }

        compress(source, compressed);
        decompress(compressed, decompressed);

        System.out.println("Original:");
        printFile(source);

        System.out.println("Compressed:");
        printFile(compressed);

        System.out.println("Decompressed:");
        printFile(decompressed);

        System.out.println("Original size: " + Files.size(source));
        System.out.println("Compressed size: " + Files.size(compressed));
        System.out.println("Decompressed size: " + Files.size(decompressed));

        System.out.println("Equal: " +
                ask3.areEqual(source, decompressed));
    }
}