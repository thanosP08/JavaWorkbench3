package I_O.new_ask;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class ask5 {

    public static List<Path> splitFile(
            Path source, Path destinationFolder, int maxBytes)
            throws IOException {

        // TODO: Implement the algorithm

        return new ArrayList<>();
    }

    public static void main(String[] args) throws IOException {

        Path source = Path.of("src/I_O/file2/ask5.bin");
        Path destinationFolder = Path.of("src/I_O/file2/parts");

        ask2.createFile(source);

        try (BufferedOutputStream out = new BufferedOutputStream(
                new FileOutputStream(source.toFile()))) {

            for (int i = 1; i <= 25; i++) {
                out.write(i);
            }
        }

        List<Path> parts = splitFile(source, destinationFolder, 10);

        for (Path part : parts) {
            System.out.println(part + " | Size: " + Files.size(part));
            ask4.printFile(part);
        }
    }
}