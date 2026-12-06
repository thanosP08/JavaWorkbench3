package I_O.examples;

import java.io.*;

public class Example2_1_ByteStreams {
    public static void main(String[] args) throws IOException {
        File dir = new File("src/I_O/examples/demo-data/byte-streams");
        dir.mkdirs();
        File file = new File(dir, "bytes.bin");

        // write(int) writes only the lowest 8 bits.
        try (OutputStream out = new FileOutputStream(file)) {
            out.write(10);
            out.write(255);
            out.write(256); // stored as 0
        }

        // read() returns 0..255, or -1 at EOF.
        try (InputStream in = new FileInputStream(file)) {
            int value;
            while ((value = in.read()) != -1) {
                System.out.println(value);
            }
        }
        // Expected: 10, 255, 0 (one per line).
    }
}
