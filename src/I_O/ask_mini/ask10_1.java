package I_O.ask_mini;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class ask10_1 {
    // Εγγραφή int[]
    static void saveIntArray(Path path, int[] arr) throws IOException {
        try (DataOutputStream dos = new DataOutputStream(
                new BufferedOutputStream(Files.newOutputStream(path)))) {
            dos.writeInt(arr.length);
            for (int v : arr) {
                dos.writeInt(v);
            }
        }
    }

    // Ανάγνωση int[]
    static int[] loadIntArray(Path path) throws IOException {
        try (DataInputStream dis = new DataInputStream(
                new BufferedInputStream(Files.newInputStream(path)))) {
            int length = dis.readInt();
            int[] arr = new int[length];
            for (int i = 0; i < length; i++) {
                arr[i] = dis.readInt();
            }
            return arr;
        }
    }
    public static void main(String[] args) {
        Path path = Paths.get("src/I_O/ask_mini/filesmini/ask10_1.bin");
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        try {
            saveIntArray(path, arr);
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
        int[] arr2 = new int[0];
        try {
            arr2 = loadIntArray(path);
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
        for (int i = 0; i < arr2.length; i++) {
            System.out.print(arr2[i] + " ");
        }
    }
}
