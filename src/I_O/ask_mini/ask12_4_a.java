package I_O.ask_mini;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

public class ask12_4_a {
    static class Node implements Serializable {
        private static final long serialVersionUID = 1L;
        String name;
        int value;
        Node next;
        public Node(String name, int value, Node next) {
            this.name = name;
            this.value = value;
            this.next = next;
        }
        @Override
        public String toString() {
            return "name=" + name + ", value=" + value + ", next=" + (next==null?"null":next.name);
        }
    }
    public static void main(String[] args) throws IOException {
        Path path = Path.of("src/I_O/ask_mini/filesmini/ask12_4_a.bin");
        Node a = new Node("A", 10,null);
        Node b = new Node("B", 20,null);
        a.next = b;
        b.next = a;
        try(ObjectOutputStream oos = new ObjectOutputStream(
                new BufferedOutputStream(Files.newOutputStream(path)))) {
            oos.writeObject(a);
            a.value = 99;
            oos.writeObject(a);
            oos.reset();
            a.value = 500;
            oos.writeObject(a);
        }

        try(ObjectInputStream ois = new ObjectInputStream(
                new BufferedInputStream(Files.newInputStream(path)))) {
            System.out.println(ois.readObject());
            System.out.println(ois.readObject());
            System.out.println(ois.readObject());
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
