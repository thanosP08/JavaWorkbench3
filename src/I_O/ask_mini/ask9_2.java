package I_O.ask_mini;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Path;

public class ask9_2 {
    public static void main(String[] args) {
        Path path = Path.of("src/I_O/ask_mini/filesmini/ask1.bin");
        try(BufferedInputStream bis = new BufferedInputStream(new FileInputStream(path.toFile()))) {
            if(bis.markSupported()) {
                bis.mark(4);
                byte[] data = bis.readNBytes(2);
                for (byte datum : data) {
                    System.out.println(datum);
                }
                bis.reset();
                System.out.println("first byte: " + bis.read());
            }
        }catch (IOException e){
            e.printStackTrace();
        }
    }
}
