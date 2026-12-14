package I_O.ask_mini;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class ask8_8 {

    static long copyFile(Path src, Path dst) throws IOException {
        long totalBytes = 0;

        try (InputStream in = Files.newInputStream(src);
             OutputStream out = Files.newOutputStream(dst)) {

            byte[] buffer = new byte[8192]; // 8 KB buffer
            int bytesRead;

            while ((bytesRead = in.read(buffer)) != -1) {
                out.write(buffer, 0, bytesRead);
                totalBytes += bytesRead;
            }
        }
        return totalBytes;
    }

    static long copyFile2(InputStream in, OutputStream out) throws IOException {
        return in.transferTo(out); // Επιστρέφει long (συνολικά bytes) και δεν κλείνει τα streams
    }

    public static void main(String[] args) {
        Path src = Path.of("src/I_O/ask_mini/filesmini/ask1.bin");
        Path dst = Path.of("src/I_O/ask_mini/filesmini/ask1_copy.bin");

        try {
            long copied = copyFile(src, dst);
            System.out.println("Αντιγράφηκαν συνολικά: " + copied + " bytes");
        } catch (IOException e) {
            System.out.println("Σφάλμα αντιγραφής: " + e.getMessage());
        }
    }
}