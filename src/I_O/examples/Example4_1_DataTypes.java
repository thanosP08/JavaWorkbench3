package I_O.examples;

import java.io.*;

public class Example4_1_DataTypes {
    public static void main(String[] args) throws IOException {
        File dir = new File("src/I_O/examples/demo-data/data-types");
        dir.mkdirs();
        File file = new File(dir, "record.bin");

        try (DataOutputStream out = new DataOutputStream(new FileOutputStream(file))) {
            out.writeInt(42);       // 4 bytes
            out.writeDouble(9.5);   // 8 bytes
            out.writeBoolean(true); // 1 byte
            out.writeUTF("Java");   // 2-byte length + 4 bytes for ASCII
        }

        try (DataInputStream in = new DataInputStream(new FileInputStream(file))) {
            // Read in exactly the same order and type.
            System.out.println(in.readInt());
            System.out.println(in.readDouble());
            System.out.println(in.readBoolean());
            System.out.println(in.readUTF());
            System.out.println(in.read()); // -1 (EOF)
        }
        System.out.println(file.length()); // 19
        // writeUTF uses modified UTF-8; non-ASCII text may occupy more bytes.
    }
}
