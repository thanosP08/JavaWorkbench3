package I_O.ask_mini;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class ask9_4 {
    public static void main(String[] args) {
        Path path = Path.of("src/I_O/ask_mini/filesmini/ask9_4");
        try (OutputStream out = new BufferedOutputStream(
                Files.newOutputStream(path))) {
            out.write(new byte[]{1, 2, 3, 4, 5});
        } catch (IOException e) {
            e.printStackTrace();
        }
        try (OutputStream out = new BufferedOutputStream(
                Files.newOutputStream(path, StandardOpenOption.CREATE, StandardOpenOption.APPEND))) {
            out.write(new byte[]{6, 7, 8});
        } catch (IOException e) {
            e.printStackTrace();
        }
        try(BufferedInputStream bis = new BufferedInputStream(new FileInputStream(path.toFile()))){
            byte[] buffer = bis.readAllBytes();
            for (byte b : buffer) {
                System.out.println(b);
            }
        }catch (IOException e) {
            e.printStackTrace();
        }
    }
}
