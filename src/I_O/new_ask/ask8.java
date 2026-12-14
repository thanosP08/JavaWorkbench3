package I_O.new_ask;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

public class ask8 {
    //NOT READY
    public static <T> void printFile(Path path, Class<T> type) throws IOException {
        if (Files.notExists(path)) {
            throw new FileNotFoundException(path.toString());
        }
        if (!Files.isRegularFile(path) || !path.getFileName().toString().endsWith(".bin")) {
            throw new IOException(path + " is not a regular .bin file.");
        }

        try (DataInputStream dis = new DataInputStream(new BufferedInputStream(Files.newInputStream(path)))) {
            while (true) {
                if (type == Integer.class) {
                    System.out.println(dis.readInt());
                } else if (type == Double.class) {
                    System.out.println(dis.readDouble());
                } else if (type == String.class) {
                    System.out.println(dis.readUTF());
                } else if (type == Character.class) {
                    System.out.print(dis.readChar());
                } else if (type == Byte.class) {
                    System.out.println(dis.readByte()); // ή dis.readUnsignedByte() για τιμές 0-255
                } else {
                    throw new IllegalArgumentException("Unsupported type: " + type.getName());
                }
            }
        } catch (EOFException e) {
            // Τέλος αρχείου - κανονικός τερματισμός
        }
    }
    public static void main(String[] args) {

    }
}
