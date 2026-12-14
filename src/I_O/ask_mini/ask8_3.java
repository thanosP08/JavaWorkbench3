package I_O.ask_mini;

import I_O.new_ask.ask8;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Path;

public class ask8_3 {
    public static void main(String[] args) throws IOException {
        Path path = Path.of("src/I_O/ask_mini/filesmini/ask1.bin");
        byte[] data = { 10, 20, 30, 40, 50, 60, 70, 80 };
        try(FileOutputStream fos = new FileOutputStream(path.toFile())) {
            fos.write(data, 2, 4);
        }catch(IOException e) {
            e.printStackTrace();
        }
        try(FileInputStream fis = new FileInputStream(path.toFile())) {
            int val;
            while ((val = fis.read()) != -1) {
                System.out.println(val);
            }
        }catch(IOException e) {
            e.printStackTrace();
        }
        System.out.println("=====");
        ask8.printFile(path,Byte.class);
    }
}
