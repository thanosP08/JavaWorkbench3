package I_O.examples;

import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.stream.Stream;

public class Example7_6_ListAndWalk {
    public static void main(String[] args) throws IOException {
        Path root = Path.of("src/I_O/examples/demo-data/search");
        Path nested = root.resolve("nested");
        Files.createDirectories(nested);
        Path first = root.resolve("first.bin");
        Path second = nested.resolve("second.bin");
        if (!Files.exists(first)) Files.createFile(first);
        if (!Files.exists(second)) Files.createFile(second);

        // list: only immediate children, not root itself.
        try (Stream<Path> paths = Files.list(root)) {
            paths.forEach(System.out::println);
        }

        // walk: includes root itself, then descendants.
        try (Stream<Path> paths = Files.walk(root, 1)) {
            System.out.println(paths.filter(Files::isRegularFile).count()); // 1
        }

        try (Stream<Path> paths = Files.walk(root)) {
            List<Path> binaries = paths.filter(Files::isRegularFile)
                    .filter(p -> p.getFileName().toString().endsWith(".bin"))
                    .toList();
            binaries.forEach(System.out::println);
            System.out.println(binaries.size()); // 2 in a clean demo directory
        }
        // A stream cannot be reused after a terminal operation.
        // Ordering of sibling entries is not guaranteed.
    }
}
