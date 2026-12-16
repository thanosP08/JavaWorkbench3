package I_O.ask_mini;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class ask10_5 {
    static void saveMap(Path path, Map<String, Integer> map) throws IOException {
        try (DataOutputStream dos = new DataOutputStream(
                new BufferedOutputStream(Files.newOutputStream(path)))) {
            if (map == null) {
                dos.writeInt(-1);
                return;
            }
            dos.writeInt(map.size());
            for (Map.Entry<String, Integer> entry : map.entrySet()) {
                String key = entry.getKey();
                Integer val = entry.getValue();

                if (key == null) {
                    dos.writeBoolean(false);
                } else {
                    dos.writeBoolean(true);
                    dos.writeUTF(key);
                }

                if (val == null) {
                    dos.writeBoolean(false);
                } else {
                    dos.writeBoolean(true);
                    dos.writeInt(val);
                }
            }
        }
    }

    static Map<String, Integer> loadMap(Path path) throws IOException {
        try (DataInputStream dis = new DataInputStream(
                new BufferedInputStream(Files.newInputStream(path)))) {
            int size = dis.readInt();
            if (size == -1) {
                return null;
            }
            Map<String, Integer> map = HashMap.newHashMap(size);
            for (int i = 0; i < size; i++) {
                String key = dis.readBoolean() ? dis.readUTF() : null;
                Integer val = dis.readBoolean() ? dis.readInt() : null;
                map.put(key, val);
            }
            return map;
        }
    }

    public static void main(String[] args) throws IOException {
        Path path = Path.of("src/I_O/ask_mini/filesmini/ask10_5.bin");
        Map<String, Integer> original = new HashMap<>();
        original.put("Alex", 9);
        original.put("Maria", 10);
        original.put("Nikos", null);
        original.put(null, 5);

        saveMap(path, original);
        Map<String, Integer> loaded = loadMap(path);

        System.out.println("Original: " + original);
        System.out.println("Loaded:   " + loaded);
        System.out.println("Equal:    " + loaded.equals(original));
    }
}
