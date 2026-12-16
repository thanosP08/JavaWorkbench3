package I_O.ask_mini;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

public class ask10_4 {
    // Μία μέθοδος εγγραφής για ΟΠΟΙΟΔΗΠΟΤΕ Collection<String> (List, Set κ.λπ.)
    static void saveStringCollection(Path path, Collection<String> col) throws IOException {
        try (DataOutputStream dos = new DataOutputStream(
                new BufferedOutputStream(Files.newOutputStream(path)))) {
            if (col == null) {
                dos.writeInt(-1);
                return;
            }
            dos.writeInt(col.size());
            for (String s : col) {
                if (s == null) {
                    dos.writeBoolean(false);
                } else {
                    dos.writeBoolean(true);
                    dos.writeUTF(s);
                }
            }
        }
    }

    // Ανάγνωση σε ArrayList (με προ-δέσμευση μεγέθους για να μην κάνει resize)
    static List<String> loadStringList(Path path) throws IOException {
        try (DataInputStream dis = new DataInputStream(
                new BufferedInputStream(Files.newInputStream(path)))) {
            int size = dis.readInt();
            if (size == -1) {
                return null;
            }
            List<String> list = new ArrayList<>(size); // Αποφεύγει περιττά resizing
            for (int i = 0; i < size; i++) {
                boolean hasValue = dis.readBoolean();
                list.add(hasValue ? dis.readUTF() : null);
            }
            return list;
        }
    }

    static void saveStringSet(Path path, Set<String> col) throws IOException {
        try (DataOutputStream dos = new DataOutputStream(
                new BufferedOutputStream(Files.newOutputStream(path)))) {
            if (col == null) {
                dos.writeInt(-1);
                return;
            }
            dos.writeInt(col.size());
            for (String s : col) {
                if (s == null) {
                    dos.writeBoolean(false);
                } else {
                    dos.writeBoolean(true);
                    dos.writeUTF(s);
                }
            }
        }
    }

    static Set<String> loadStringSet(Path path) throws IOException {
        try (DataInputStream dis = new DataInputStream(
                new BufferedInputStream(Files.newInputStream(path)))) {
            int size = dis.readInt();
            if (size == -1) {
                return null;
            }
            Set<String> set = new HashSet<>(size); // Αποφεύγει περιττά resizing
            for (int i = 0; i < size; i++) {
                boolean hasValue = dis.readBoolean();
                set.add(hasValue ? dis.readUTF() : null);
            }
            return set;
        }
    }

    public static void main(String[] args) throws IOException {
        Path path_list = Paths.get("src/I_O/ask_mini/filesmini/ask10_4_List.bin");
        Path path_set = Paths.get("src/I_O/ask_mini/filesmini/ask10_4_Set.bin");
        //list
        System.out.println("LIST:");
        ArrayList<String> list =new ArrayList<>();
        list.add("Java");
        list.add("Python");
        list.add("JavaScript");
        saveStringCollection(path_list, list);
        List<String> list2 = loadStringList(path_list);
        if (list2 == null) {
            return;
        }
        for (String s : list2) {
            System.out.println(s);
        }
        //set
        System.out.println("SET:");
        HashSet<String> set = new HashSet<>();
        set.add("Java");
        set.add("Python");
        set.add("JavaScript");
        saveStringSet(path_set, set);
        Set<String> set2 = loadStringSet(path_set);
        if (set2 == null) {
            return;
        }
        for (String s : set2) {
            System.out.println(s);
        }
    }
}
