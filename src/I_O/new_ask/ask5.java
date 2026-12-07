package I_O.new_ask;

import java.io.*;
import java.nio.file.*;
import java.util.*;

public class ask5 {

    public static List<Path> splitFile(
            Path source, String paths_skeleton, int maxBytes)
            throws IOException {

        long size = Files.size(source);
        int cnt=0,arr_index=0;
        ArrayList<Path> parts = new ArrayList<>();
        ArrayList<Integer> data = new ArrayList<>();

        try(BufferedInputStream in = new BufferedInputStream(new FileInputStream(source.toFile()))) {
            int val;
            while((val = in.read()) != -1) {
                data.add(val);
            }
        }
        while (maxBytes <= size) {
            size -= maxBytes;
            cnt++;
            Path part = Path.of(paths_skeleton+cnt+".bin");
            try(BufferedOutputStream out = new BufferedOutputStream(new FileOutputStream(part.toFile()))) {
                for (int i = 1; i <= maxBytes; i++) {
                    out.write(data.get(arr_index ++));
                }
            }catch (IOException e) {
                System.out.println("Error: " + e.getMessage());
                throw e;
            }
            parts.add(part);
        }
        if (size >0) {
            cnt++;
            Path part = Path.of(paths_skeleton+cnt+".bin");
            try(BufferedOutputStream out = new BufferedOutputStream(new FileOutputStream(part.toFile()))) {
                for (int i = 1; i <= size; i++) {
                    out.write(data.get(arr_index ++));
                }
            }catch (IOException e) {
                System.out.println("Error: " + e.getMessage());
                throw e;
            }
            parts.add(part);
        }
        return parts;
    }

    public static void main(String[] args) throws IOException {
        String paths_skeleton = "src/I_O/file2/new_ask/part_";
        Path source = Path.of("src/I_O/file2/ask5.bin");
        ask2.createFile(source);
        ask2.createDirectory(Path.of(paths_skeleton));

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