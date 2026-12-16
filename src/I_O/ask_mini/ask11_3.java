package I_O.ask_mini;
//ERROR ASK lesson 11.3
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;


public class ask11_3 {
    static class Box implements Serializable {
        int value;
        Box(int value) {
            this.value = value;
            System.out.println(this.value);
            System.out.println("Constructor called!");
        }

    }
    static class PlainObject {//no implements Serializable -> java.io.NotSerializableException
        int value;
        PlainObject(int value) {
            this.value = value;
        }
    }
    public static void main(String[] args) {
        Path path = Path.of("src/I_O/ask_mini/filesmini/ask11_3.bin");
        Box box = new Box(42);
        try(ObjectOutputStream oos = new ObjectOutputStream(
                new BufferedOutputStream(Files.newOutputStream(path)))) {
            oos.writeObject(box);
            oos.writeObject(new PlainObject(42));
        }catch (IOException e) {
            System.err.println("Error: " + e);
        }
        try(ObjectInputStream ois = new ObjectInputStream(
                new BufferedInputStream(Files.newInputStream(path)))) {
            Object obj = ois.readObject();
            if(obj instanceof Box box1){
                System.out.println(box1.value);
            }
        }catch (IOException |ClassNotFoundException e) {
            System.err.println("Error: " + e);
        }
    }
}
