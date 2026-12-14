package I_O.new_ask;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
public class ask6 {
    public static void main(String[] args) throws IOException {

        byte[] header  = { 0x50, 0x4B, 0x01 };          // 3 bytes
        byte[] payload = { 10, 20, 30, 40, 50 };        // 5 bytes
        byte[] footer  = { (byte) 0xFF, (byte) 0xFE };  // 2 bytes

        Path path = Path.of("src/I_O/files/packet.bin");
        try(FileOutputStream fos = new FileOutputStream(path.toFile())) {
            fos.write(header);
            fos.write(payload);
        }catch (IOException e) {
            System.out.println("Error: "+e.getMessage());
        }

        try(FileOutputStream fos = new FileOutputStream(path.toFile(),true)) {
            fos.write(footer);
        }catch (IOException e) {
            System.out.println("Error: "+e.getMessage());
        }
        System.out.println(Files.size(path));
    }
}
