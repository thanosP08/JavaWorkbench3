package I_O.examples;

import java.io.*;

public class Example3_1_CopyAndFilter {
    static void copy(File source, File destination) throws IOException {
        try (InputStream in = new FileInputStream(source);
             OutputStream out = new FileOutputStream(destination)) {
            int value;
            while ((value = in.read()) != -1) {
                out.write(value);
            }
        }
    }

    static void keepEven(File source, File destination) throws IOException {
        try (InputStream in = new FileInputStream(source);
             OutputStream out = new FileOutputStream(destination)) {
            int value;
            while ((value = in.read()) != -1) {
                if (value % 2 == 0) out.write(value);
            }
        }
    }

    public static void main(String[] args) throws IOException {
        File dir = new File("src/I_O/examples/demo-data/copy-filter");
        dir.mkdirs();
        File source = new File(dir, "source.bin");
        File copy = new File(dir, "copy.bin");
        File filtered = new File(dir, "even.bin");

        try (OutputStream out = new FileOutputStream(source)) {
            for (int i = 1; i <= 6; i++) out.write(i);
        }
        // Source and destination must be different files.
        copy(source, copy);
        keepEven(source, filtered);
        System.out.println(copy.length()); // 6
        System.out.println(filtered.length()); // 3 (2, 4, 6)
    }
}
