package I_O.ask_mini;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class ask9_6 {
    public static void main(String[] args) {
        Path src = Path.of("src/I_O/ask_mini/filesmini/file9_1_hightSpeed");
        Path dstSlow = Path.of("src/I_O/ask_mini/filesmini/file9_6_copy_slow.bin");
        Path dstFast = Path.of("src/I_O/ask_mini/filesmini/file9_6_copy_fast.bin");

        // 1. Αργός τρόπος: 1 byte τη φορά χωρίς buffer
        long start = System.nanoTime();
        try (InputStream in = Files.newInputStream(src);
             OutputStream out = Files.newOutputStream(dstSlow)) {

            int val;
            while ((val = in.read()) != -1) {
                out.write(val);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        double slowMs = (System.nanoTime() - start) / 1_000_000.0;
        System.out.printf("Slow (1 byte): %.2f ms%n", slowMs);

        // 2. Γρήγορος τρόπος: δικός μας 8 KB buffer (ΧΩΡΙΣ περιττό Buffered*Stream)
        start = System.nanoTime();
        try (InputStream in = Files.newInputStream(src);
             OutputStream out = Files.newOutputStream(dstFast)) {

            byte[] buffer = new byte[8192];
            int bytesRead;
            while ((bytesRead = in.read(buffer)) != -1) {
                out.write(buffer, 0, bytesRead);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        double fastMs = (System.nanoTime() - start) / 1_000_000.0;
        System.out.printf("Fast (8 KB buffer): %.2f ms%n", fastMs);
    }
}