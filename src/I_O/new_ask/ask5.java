package I_O.new_ask;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class ask5 {
    public static List<Path> splitFile(
            Path source, String paths_skeleton, int maxBytes)
            throws IOException {

        if (maxBytes <= 0) {
            throw new IllegalArgumentException("Invalid maxBytes");
        }

        ArrayList<Path> parts = new ArrayList<>();
        int partNumber = 1;

        try (BufferedInputStream in = new BufferedInputStream(
                new FileInputStream(source.toFile()))) {

            int current = in.read();

            while (current != -1) {

                Path part = Path.of(paths_skeleton + partNumber + ".bin");

                try (BufferedOutputStream out = new BufferedOutputStream(
                        new FileOutputStream(part.toFile()))) {

                    int bytesWritten = 0;

                    while (current != -1 && bytesWritten < maxBytes) {
                        out.write(current);
                        bytesWritten++;
                        current = in.read();
                    }
                }

                parts.add(part);
                partNumber++;
            }
        }

        return parts;
    }

    public static void main(String[] args) throws IOException {
        String paths_skeleton = "src/I_O/file2/new_ask/part_";
        Path source = Path.of("src/I_O/file2/ask5.bin");
        Path directory = Path.of("src/I_O/file2/new_ask");
        ask2.createFile(source);
        ask2.createDirectory(directory);

        try (BufferedOutputStream out = new BufferedOutputStream(
                new FileOutputStream(source.toFile()))) {

            for (int i = 1; i <= 37; i++) {
                out.write(i);
            }
        }

        List<Path> parts = splitFile(source, paths_skeleton, 10);

        for (Path part : parts) {
            System.out.println(part + " | Size: " + Files.size(part));
            ask4.printFile(part);
        }
    }
}