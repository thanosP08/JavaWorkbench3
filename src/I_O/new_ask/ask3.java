package I_O.new_ask;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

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
    public static boolean areEqual(Path path1, Path path2) throws IOException {
        if (Files.notExists(path1) || Files.notExists(path2)) {
            return false;
        }
        try (InputStream in1 = Files.newInputStream(path1);
            InputStream in2 = Files.newInputStream(path2);) {
            if (in1.read() != in2.read()) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        Path path1 = Path.of("src/I_O/file2/a.bin");
        Path path2 = Path.of("src/I_O/file2/b.bin");
        try(OutputStream os1 = Files.newOutputStream(path1);
            OutputStream os2 = Files.newOutputStream(path2)) {
            os1.write(1);
            os2.write(1);
            os1.write(2);
            os2.write(3);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            System.out.println(areEqual(path1,path2));
        }catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }


    }
}
