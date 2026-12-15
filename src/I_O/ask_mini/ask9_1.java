package I_O.ask_mini;

import java.io.*;
import java.nio.file.Path;

public class ask9_1 {
    public static void main(String[] args) throws IOException {
        Path path_lowSpeed = Path.of("src/I_O/ask_mini/filesmini/file9_1_lowSpeed");
        Path path_highSpeed = Path.of("src/I_O/ask_mini/filesmini/file9_1_hightSpeed");

        long start_1 = 0,start_2 = 0;
        try(FileOutputStream fos = new FileOutputStream(path_lowSpeed.toFile());) {
            long start1 = System.currentTimeMillis();
            for (int i = 0; i < 1000000; i++) {
                fos.write(65);
            }
            long end = System.currentTimeMillis();
            start_1 = end - start1;
        }

        try(BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(path_highSpeed.toFile()),32 * 1024)) {
            long start2 = System.currentTimeMillis();
            for (int i = 0; i < 1000000; i++) {
                bos.write(65);
            }
            long end = System.currentTimeMillis();
            start_2 = end - start2;
        }catch (IOException e){
            e.printStackTrace();
        }
        System.out.println(start_1);
        System.out.println(start_2);
    }
}
