package I_O.ask_mini;

import java.io.*;
import java.nio.file.Path;

public class ask9_5 {
    public static void main(String[] args) {
        Path path = Path.of("src/I_O/ask_mini/filesmini/file9_5.bin");
        try (DataOutputStream dos = new DataOutputStream(
                new BufferedOutputStream(new FileOutputStream(path.toFile())))) {
            dos.writeInt(42);
            dos.writeDouble(3.14);
            dos.writeUTF("OK");
        }catch (IOException e){
            e.printStackTrace();
        }
        try(DataInputStream dis = new DataInputStream(new BufferedInputStream(new FileInputStream(path.toFile())))) {
            System.out.println(dis.readInt());
            System.out.println(dis.readDouble());
            System.out.println(dis.readUTF());
        }catch (IOException e){
            e.printStackTrace();
        }
    }
}
