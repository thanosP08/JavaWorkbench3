package I_O.examples;

import java.io.*;
import java.nio.file.*;
import static java.nio.file.StandardOpenOption.*;

public class Example7_7_OpenOptions {
    static void printBytes(Path file) throws IOException {
        try (InputStream in = Files.newInputStream(file, READ)) {
            int value;
            while ((value = in.read()) != -1) System.out.print(value + " ");
            System.out.println();
        }
    }

    public static void main(String[] args) throws IOException {
        Path root = Path.of("src/I_O/examples/demo-data/open-options");
        Files.createDirectories(root);
        Path file = root.resolve("data.bin");

        // CREATE permits existing files; TRUNCATE_EXISTING clears them.
        try (OutputStream out = Files.newOutputStream(file, WRITE, CREATE, TRUNCATE_EXISTING)) {
            out.write(10);
            out.write(20);
        }
        try (OutputStream out = Files.newOutputStream(file, WRITE, APPEND)) {
            out.write(30);
        }
        printBytes(file); // 10 20 30

        // WRITE alone starts at the beginning, without truncating.
        try (OutputStream out = Files.newOutputStream(file, WRITE)) {
            out.write(40);
        }
        printBytes(file); // 40 20 30

        try (OutputStream out = Files.newOutputStream(file, WRITE, CREATE_NEW)) {
            out.write(99);
        } catch (FileAlreadyExistsException e) {
            System.out.println("CREATE_NEW: already exists");
        }

        Path temporary = root.resolve("temporary.bin");
        try (OutputStream out = Files.newOutputStream(temporary, WRITE, CREATE, TRUNCATE_EXISTING, DELETE_ON_CLOSE)) {
            out.write(1);
        }
        System.out.println(Files.exists(temporary)); // normally false; best effort
    }
}
