package I_O.new_ask;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

public class ask7 {

    private static final byte[] PNG_MAGIC        = { (byte) 0x89, 0x50, 0x4E, 0x47 };
    private static final byte[] PDF_MAGIC        = { 0x25, 0x50, 0x44, 0x46 };
    private static final byte[] ZIP_MAGIC        = { 0x50, 0x4B, 0x03, 0x04 };
    private static final byte[] JAVA_CLASS_MAGIC = { (byte) 0xCA, (byte) 0xFE, (byte) 0xBA, (byte) 0xBE };

    public static void main(String[] args) {
        Path fakeFile = Path.of("src/I_O/files/fake.png");

        // 1. Δημιουργία «μεταμφιεσμένου» αρχείου: όνομα .png, αλλά magic bytes από PDF
        byte[] extraData = { 0x2D, 0x31, 0x2E, 0x37, 0x0A, 10, 20, 30 };

        try (OutputStream out = Files.newOutputStream(fakeFile)) {
            out.write(PDF_MAGIC); // Γράφει τα 4 magic bytes του PDF
            out.write(extraData); // Γράφει επιπλέον bytes από πίσω
        } catch (IOException e) {
            System.out.println("Σφάλμα εγγραφής: " + e.getMessage());
            return;
        }

        // 2. Ανίχνευση πραγματικού τύπου
        try {
            String realType = detectType(fakeFile);
            System.out.println(fakeFile.getFileName() + " -> Πραγματικός τύπος: " + realType);

            // Bonus δοκιμή με πραγματικό .class αρχείο (προσάρμοσε τη διαδρομή στο project σου):
            // Path classFile = Path.of("out/production/MyProject/MagicBytesDetector.class");
            // System.out.println(classFile.getFileName() + " -> Πραγματικός τύπος: " + detectType(classFile));
        } catch (IOException e) {
            System.out.println("Σφάλμα ανάγνωσης: " + e.getMessage());
        }
    }

    public static String detectType(Path path) throws IOException {
        byte[] header = new byte[4];
        int totalRead = 0;

        try (InputStream in = Files.newInputStream(path)) {
            while (totalRead < header.length) {
                int bytesRead = in.read(header, totalRead, header.length - totalRead);
                if (bytesRead == -1) {
                    break; // Τέλος αρχείου (EOF) πριν συμπληρωθούν 4 bytes
                }
                totalRead += bytesRead;
            }
        }

        if (totalRead < 4) {
            return "TOO_SHORT";
        }

        if (Arrays.equals(header, PNG_MAGIC)) {
            return "PNG";
        } else if (Arrays.equals(header, PDF_MAGIC)) {
            return "PDF";
        } else if (Arrays.equals(header, ZIP_MAGIC)) {
            return "ZIP";
        } else if (Arrays.equals(header, JAVA_CLASS_MAGIC)) {
            return "JAVA_CLASS";
        } else {
            return "UNKNOWN";
        }
    }
}