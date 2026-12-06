package I_O.examples;

import java.io.*;

public class Example5_1_BufferedStreams {
    public static void main(String[] args) throws IOException {
        File dir = new File("src/I_O/examples/demo-data/buffering");
        dir.mkdirs();
        File file = new File(dir, "buffered.bin");

        try (DataOutputStream out = new DataOutputStream(
                new BufferedOutputStream(new FileOutputStream(file)))) {
            out.writeInt(10);
            out.writeInt(20);
            out.flush(); // push buffered bytes to the underlying stream
            System.out.println(file.length()); // 8
            out.writeInt(30);
        } // closing the outer stream flushes and closes the wrapped streams

        try (DataInputStream in = new DataInputStream(
                new BufferedInputStream(new FileInputStream(file)))) {
            System.out.println(in.readInt()); // 10
            System.out.println(in.readInt()); // 20
            System.out.println(in.readInt()); // 30
            System.out.println(in.read());    // -1
        }
        // flush() does not guarantee persistence to physical storage.
    }
}
