package I_O.ask_mini;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;

public final class ask13_1_a {

    private ask13_1_a() {} // Utility class — δεν φτιάχνουμε instances

    static class Student implements Serializable {
        @Serial
        private static final long serialVersionUID = 1L;

        private String name;
        private int age;
        private double grade;

        public Student(String name, int age, double grade) {
            this.name = name;
            this.age = age;
            this.grade = grade;
        }

        @Override
        public String toString() {
            return "Student{name='" + name + "', age=" + age + ", grade=" + grade + "}";
        }
    }

    public static <T extends Serializable> void saveObject(Path path, T object) throws IOException {
        Objects.requireNonNull(path, "path cannot be null");
        Objects.requireNonNull(object, "object cannot be null");

        if (path.getParent() != null) {
            Files.createDirectories(path.getParent());
        }

        try (ObjectOutputStream oos = new ObjectOutputStream(
                new BufferedOutputStream(Files.newOutputStream(path)))) {
            oos.writeObject(object);
        }
    }

    public static <T extends Serializable> T loadObject(Path path, Class<T> type)
            throws IOException, ClassNotFoundException {
        Objects.requireNonNull(path, "path cannot be null");
        Objects.requireNonNull(type, "type cannot be null");

        try (ObjectInputStream ois = new ObjectInputStream(
                new BufferedInputStream(Files.newInputStream(path)))) {

            ois.setObjectInputFilter(info -> {
                if (info.depth() > 10 || info.arrayLength() > 10_000) {
                    return ObjectInputFilter.Status.REJECTED;
                }
                Class<?> clazz = info.serialClass();
                if (clazz != null) {
                    if (clazz == type || clazz.isArray()) {
                        return ObjectInputFilter.Status.ALLOWED;
                    }
                    return ObjectInputFilter.Status.REJECTED;
                }
                return ObjectInputFilter.Status.UNDECIDED;
            });

            Object raw = ois.readObject();
            return type.cast(raw);
        }
    }

    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Path path1 = Path.of("src/I_O/ask_mini/filesmini/ask13_1_student.bin");
        Path path2 = Path.of("src/I_O/ask_mini/filesmini/ask13_1_text.bin");

        Student student = new Student("thanos", 18, 10);
        String text = "thanos";

        // 1. Αποθήκευση
        ask13_1_a.saveObject(path1, student);
        ask13_1_a.saveObject(path2, text);

        // 2. Σωστή φόρτωση (χωρίς cast)
        Student loadedStudent = ask13_1_a.loadObject(path1, Student.class);
        System.out.println("Loaded student: " + loadedStudent);

        String loadedText = ask13_1_a.loadObject(path2, String.class);
        System.out.println("Loaded text: " + loadedText);

        // 3α. Το path2 έχει String (TC_STRING) -> το κόβει το type.cast() με ClassCastException
        try {
            Student wrong1 = ask13_1_a.loadObject(path2, Student.class);
        } catch (InvalidClassException | ClassCastException e) {
            System.out.println("Blocked (String vs Student): " + e);
        }

        // 3β. Αν αποθηκεύσεις Integer (TC_OBJECT) -> το κόβει το ObjectInputFilter με InvalidClassException
        Path path3 = Path.of("src/I_O/ask_mini/filesmini/ask13_1_int.bin");
        ask13_1_a.saveObject(path3, 42);
        try {
            Student wrong2 = ask13_1_a.loadObject(path3, Student.class);
        } catch (InvalidClassException | ClassCastException e) {
            System.out.println("Blocked (Integer vs Student): " + e);
        }
    }
}