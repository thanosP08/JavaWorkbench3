package I_O.ask_mini;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

public class ask9_3 {
    public static void main(String[] args) throws IOException {
        Path path = Path.of("src/I_O/ask_mini/filesmini/ask9_3");
        try (BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(path.toFile()))) {
            bos.write(new byte[]{1, 2, 3, 4, 5});
            System.out.println(Files.size(path));
            bos.flush();
            System.out.println(Files.size(path));
        }catch (IOException e) {
            e.printStackTrace();
        }
    }
}
