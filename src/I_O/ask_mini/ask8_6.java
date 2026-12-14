package I_O.ask_mini;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Path;

public class ask8_6 {
    public static void main(String[] args) throws IOException {
        Path path = Path.of("src/I_O/ask_mini/filesmini/ask1.bin");

        try(FileInputStream fis = new FileInputStream(path.toFile())) {
            byte[] firstHalf = fis.readNBytes(2);
            byte[] secondHalf = fis.readAllBytes();
            for(int i = 0; i < firstHalf.length; i++){
                System.out.println(firstHalf[i]);
            }
            for(int i = 0; i < secondHalf.length; i++){
                System.out.println(secondHalf[i]);
            }
        }catch(IOException e) {
            e.printStackTrace();
        }

    }
}
