package I_O.new_ask;

import java.io.*;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class ask9 {
    public static void main(String[] args)  {
        Path path = Path.of("src/I_O/files/customers.bin");
        Map<Integer, Long> index = new HashMap<>();
        int change_age_id = 2;
        try (RandomAccessFile raf = new RandomAccessFile(path.toFile(), "rw")) {
            raf.setLength(0);
            index.put(1, raf.getFilePointer());
            raf.writeInt(1);
            raf.writeUTF("Alex");
            raf.writeInt(25);

            index.put(2, raf.getFilePointer());
            raf.writeInt(2);
            raf.writeUTF("Maria");
            raf.writeInt(30);

            index.put(3, raf.getFilePointer());
            raf.writeInt(3);
            raf.writeUTF("John");
            raf.writeInt(22);

            raf.seek(index.get(change_age_id));
            raf.readInt();
            raf.readUTF();
            raf.writeInt(35);
            raf.seek(index.get(change_age_id));
            System.out.println(raf.readInt());
            System.out.println(raf.readUTF());
            System.out.println(raf.readInt());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
