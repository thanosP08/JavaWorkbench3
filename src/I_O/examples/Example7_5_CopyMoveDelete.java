package I_O.examples;

import java.io.*;
import java.nio.file.*;

public class Example7_5_CopyMoveDelete {
    public static void main(String[] args) throws IOException {
        Path root = Path.of("src/I_O/examples/demo-data/file-management");
        Files.createDirectories(root);
        Path source = root.resolve("source.bin");
        Path copy = root.resolve("copy.bin");
        Path moved = root.resolve("moved.bin");

        try (OutputStream out = Files.newOutputStream(source)) {
            out.write(42);
        }
        Files.copy(source, copy, StandardCopyOption.REPLACE_EXISTING);
        System.out.println(Files.exists(source)); // true
        Files.move(copy, moved, StandardCopyOption.REPLACE_EXISTING);
        System.out.println(Files.exists(copy)); // false
        System.out.println(Files.size(moved)); // 1

        Files.delete(moved);
        System.out.println(Files.deleteIfExists(moved)); // false
        // Only demo files are modified. Nonempty directories cannot be deleted
        // by Files.delete or Files.deleteIfExists.
    }
}
