package I_O.ask_mini;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class ask10_2 {
    static void saveStringArray(Path path, String[] arr) {
        try(DataOutputStream dos = new DataOutputStream(new BufferedOutputStream(Files.newOutputStream(path)))) {
            if (arr ==null) {
                dos.writeInt(-1);
                return;
            }
            dos.writeInt(arr.length);
            for (String s : arr) {
                if (s == null) {
                    dos.writeBoolean(false);
                } else {
                    dos.writeBoolean(true);
                    dos.writeUTF(s);
                }
            }

        }catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static String[] loadStringArray(Path path) throws IOException {
        try (DataInputStream dis = new DataInputStream(
                new BufferedInputStream(Files.newInputStream(path)))) {
            int length = dis.readInt();
            if (length == -1) { // Sentinel για null πίνακα
                return null;
            }
            String[] arr = new String[length];
            for (int i = 0; i < length; i++) {
                boolean hasValue = dis.readBoolean();
                arr[i] = hasValue ? dis.readUTF() : null;
            }
            return arr;
        }
    }
    public static void main(String[] args) throws IOException {
        Path path = Paths.get("src/I_O/ask_mini/filesmini/ask10_2.bin");
        String[] words = {"Java", null, "Binary", "", null};
        saveStringArray(path,words);
        String[] wordsLoaded = loadStringArray(path);
        if (wordsLoaded == null) {
            System.err.println("null");
        }
        assert wordsLoaded != null;
        for (String s : wordsLoaded) {
            System.out.println(s);
        }
    }
}
