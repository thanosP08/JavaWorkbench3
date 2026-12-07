package I_O.new_ask;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class ask1 {
    public static int countByte(Path path, int target) throws IOException {
        int count = 0;
        try(BufferedInputStream bif = new BufferedInputStream(new FileInputStream(path.toFile()))) {
            int val;
            while((val = bif.read()) != -1) {
                if (val == target) {
                    count++;
                }
            }
        }
        return count;
    }

    public static int maxConsecutive(Path path, int target)
            throws IOException {
        int max = 0;
        try(BufferedInputStream bif = new BufferedInputStream(new FileInputStream(path.toFile()))) {
            int val,count=0;
            while((val = bif.read()) != -1) {
                if (val == target) {
                    count++;
                } else {
                    if (count > max) {
                        max = count;
                    }
                    count = 0;
                }
            }
            if (count > max) {
                max = count;
            }
        }
        return max;
    }
    public static void main(String[] args) throws IOException {
        Path path = Path.of("src/I_O/file2/ask1.bin");

        Files.createDirectories(path.getParent());

        try (OutputStream out = Files.newOutputStream(path)) {
            out.write(5);
            out.write(2);
            out.write(5);
            out.write(5);
            out.write(3);
            out.write(5);
            out.write(5);
            out.write(5);
            out.write(8);
            out.write(5);
        }

        System.out.println(countByte(path, 5));       // 7
        System.out.println(maxConsecutive(path, 5));  // 3

        System.out.println(countByte(path, 2));       // 1
        System.out.println(maxConsecutive(path, 2));  // 1

        System.out.println(countByte(path, 9));       // 0
        System.out.println(maxConsecutive(path, 9));  // 0
    }
}
