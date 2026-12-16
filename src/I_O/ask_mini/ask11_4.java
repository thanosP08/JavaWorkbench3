package I_O.ask_mini;

import java.io.BufferedOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ask11_4 {

    static void saveWithDOS(Path path, List<Student> list) throws IOException {
        try (DataOutputStream dos = new DataOutputStream(
                new BufferedOutputStream(Files.newOutputStream(path)))) {
            if (list == null) {
                dos.writeInt(-1);
                return;
            }
            dos.writeInt(list.size()); // Για άδεια λίστα γράφει απλώς 0
            for (Student s : list) {
                dos.writeUTF(s.getName());
                dos.writeInt(s.getAge());
                dos.writeDouble(s.getGrade());
            }
        }
    }

    static void saveWithOOS(Path path, List<Student> list) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new BufferedOutputStream(Files.newOutputStream(path)))) {
            if (list == null) {
                oos.writeInt(-1);
                return;
            }
            oos.writeInt(list.size());
            for (Student s : list) {
                oos.writeObject(s);
            }
        }
    }

    public static void main(String[] args) throws IOException {
        Path pathDOS = Path.of("src/I_O/ask_mini/filesmini/ask11_4_DOS.bin");
        Path pathOOS = Path.of("src/I_O/ask_mini/filesmini/ask11_4_OOS.bin");

        List<Student> list = new ArrayList<>(1000);
        for (int i = 0; i < 1000; i++) {
            list.add(new Student("Student_" + i, 18 + (i % 5), 5.0 + (i % 5)));
        }

        // 1. Μέτρηση DOS (περιλαμβάνει flush & close)
        long start = System.nanoTime();
        saveWithDOS(pathDOS, list);
        double dosMs = (System.nanoTime() - start) / 1_000_000.0;

        // 2. Μέτρηση OOS (περιλαμβάνει flush & close)
        start = System.nanoTime();
        saveWithOOS(pathOOS, list);
        double oosMs = (System.nanoTime() - start) / 1_000_000.0;

        System.out.printf("DOS -> Time: %.2f ms | Size: %d bytes%n", dosMs, Files.size(pathDOS));
        System.out.printf("OOS -> Time: %.2f ms | Size: %d bytes%n", oosMs, Files.size(pathOOS));
    }
}