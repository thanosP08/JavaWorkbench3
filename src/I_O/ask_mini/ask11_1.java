package I_O.ask_mini;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;



public class ask11_1 {
    // Εγγραφή αντικειμένου
    static void saveStudent(Path path, Student s) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new BufferedOutputStream(Files.newOutputStream(path)))) {
            oos.writeObject(s);
        }
    }

    // Ανάγνωση αντικειμένου
    static Student loadStudent(Path path) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(
                new BufferedInputStream(Files.newInputStream(path)))) {
            Object obj = ois.readObject();
            // Ασφαλές casting με instanceof pattern matching (Java 16+)
            if (obj instanceof Student s) {
                return s;
            }
            throw new IOException("Expected Student, found: " + (obj == null ? "null" : obj.getClass().getName()));
        }
    }
    public static void main(String[] args) throws IOException {
        Path path = Path.of("src/I_O/ask_mini/filesmini/ask11_1.bin");
        Student student = new Student("Alex", 19, 9.5);
        saveStudent(path, student);
        System.out.println("size: "+Files.size(path));
        try {
            Student student1 = loadStudent(path);
            System.out.println(student1);
        }
        catch (IOException | ClassNotFoundException e) {
            System.out.println("Error: "+e.getMessage());
        }
    }
}
