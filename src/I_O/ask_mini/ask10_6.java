package I_O.ask_mini;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

public class ask10_6 {
    private static final int MAGIC = 0x41525231; // "ARR1" σε hex
    private static final short VERSION = 1;
    private static final int MAX_LENGTH = 100_000;

    static void saveSafeIntArray(Path path, int[] arr) throws IOException {
        try (DataOutputStream dos = new DataOutputStream(
                new BufferedOutputStream(Files.newOutputStream(path)))) {
            dos.writeInt(MAGIC);     // 1. Υπογραφή αρχείου (4 bytes)
            dos.writeShort(VERSION); // 2. Έκδοση format (2 bytes)
            dos.writeInt(arr.length);
            for (int v : arr) {
                dos.writeInt(v);
            }
        }
    }

    static int[] loadSafeIntArray(Path path) throws IOException {
        try (DataInputStream dis = new DataInputStream(
                new BufferedInputStream(Files.newInputStream(path)))) {
            // 1. Έλεγχος Magic Number
            int magic = dis.readInt();
            if (magic != MAGIC) {
                throw new IOException("Invalid file format (bad magic number)");
            }
            // 2. Έλεγχος Version
            short version = dis.readShort();
            if (version != VERSION) {
                throw new IOException("Unsupported version: " + version);
            }
            // 3. Έλεγχος ορίων πριν τη δέσμευση μνήμης
            int length = dis.readInt();
            if (length < 0 || length > MAX_LENGTH) {
                throw new IOException("Corrupted array length: " + length);
            }
            int[] arr = new int[length];
            for (int i = 0; i < length; i++) {
                arr[i] = dis.readInt();
            }
            // 4. Προαιρετικά: έλεγχος αν υπάρχουν έξτρα σκουπίδια στο τέλος
            if (dis.read() != -1) {
                throw new IOException("Unexpected trailing bytes in file");
            }
            return arr;
        }
    }
    public static void main(String[] args) throws IOException {
        Path okPath = Path.of("src/I_O/ask_mini/filesmini/ask10_6_ok.bin");
        Path badMagicPath = Path.of("src/I_O/ask_mini/filesmini/ask10_6_bad_magic.bin");
        Path badLenPath = Path.of("src/I_O/ask_mini/filesmini/ask10_6_bad_len.bin");

        // 1. Κανονική εγγραφή & ανάγνωση
        int[] original = {10, 20, 30};
        saveSafeIntArray(okPath, original);
        int[] loaded = loadSafeIntArray(okPath);
        System.out.println("OK: " + Arrays.toString(loaded));

        // 2. Τεστ με λάθος Magic Number
        try (DataOutputStream dos = new DataOutputStream(Files.newOutputStream(badMagicPath))) {
            dos.writeInt(0x12345678); // Λάθος υπογραφή
            dos.writeShort(VERSION);
            dos.writeInt(3);
        }
        try {
            loadSafeIntArray(badMagicPath);
        } catch (IOException e) {
            System.out.println("Έπιασε λάθος magic: " + e.getMessage());
        }

        // 3. Τεστ με ψεύτικο τεράστιο length (προστασία από OutOfMemoryError)
        try (DataOutputStream dos = new DataOutputStream(Files.newOutputStream(badLenPath))) {
            dos.writeInt(MAGIC);
            dos.writeShort(VERSION);
            dos.writeInt(999_999_999); // Πάνω από το MAX_LENGTH
        }
        try {
            loadSafeIntArray(badLenPath);
        } catch (IOException e) {
            System.out.println("Έπιασε λάθος length: " + e.getMessage());
        }
    }
}
