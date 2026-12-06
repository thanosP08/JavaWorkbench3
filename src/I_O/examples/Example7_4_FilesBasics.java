package I_O.examples;

import java.io.IOException;
import java.nio.file.*;

public class Example7_4_FilesBasics {
    public static void main(String[] args) throws IOException {
        Path root = Path.of("src/I_O/examples/demo-data/files-basics");
        Files.createDirectories(root);
        Path child = root.resolve("child");
        if (!Files.exists(child)) Files.createDirectory(child);

        Path file = child.resolve("empty.bin");
        if (!Files.exists(file)) Files.createFile(file);
        System.out.println(Files.exists(file)); // true
        System.out.println(Files.isRegularFile(file)); // true
        System.out.println(Files.isDirectory(child)); // true
        System.out.println(Files.size(file)); // 0 for an empty demo file
        // createDirectory requires an existing parent.
        // createDirectories creates missing parents and tolerates existing directories.
        // createFile fails if the target already exists.
    }
}
