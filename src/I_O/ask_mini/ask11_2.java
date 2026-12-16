package I_O.ask_mini;
//ERROR ASK lesson 11.2
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class ask11_2 {
    public static void main(String[] args) throws IOException {
        Path path = Path.of("src/I_O/ask_mini/filesmini/ask11_2.bin");
        Student student1 = new Student("Eleni", 17, 9);
        Student student2 = new Student("Thanos", 18, 10);
        Student student3 = new Student("Alex", 19, 9.5);
        Student student4 = new Student("Nikos", 19, 9.5);

        try(ObjectOutputStream oos = new ObjectOutputStream(new BufferedOutputStream(Files.newOutputStream(path)))){
            oos.writeObject(student1);
            oos.writeObject(student2);
            oos.writeObject(student3);
        }catch(IOException e){
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println("Size: "+Files.size(path));
        try(ObjectOutputStream oos = new ObjectOutputStream(
                new BufferedOutputStream(Files.newOutputStream(path,StandardOpenOption.APPEND)))){// Error here
            oos.writeObject(student4);
        }catch(IOException e){
            System.out.println("Error: " + e.getMessage());
        }

        try(ObjectInputStream ois = new ObjectInputStream(new BufferedInputStream(Files.newInputStream(path)))) {
            while (true) {
                if (ois.readObject() instanceof Student s) {
                    System.out.println(s);
                }
            }
        } catch (ClassNotFoundException e) {
            System.out.println("Error1: " + e.getMessage());
        }catch (StreamCorruptedException e){
            System.out.println("Error2: " + e.getMessage()); //<-
        }catch (EOFException _) {
            System.out.println("all ok"); //never
        }
    }
}
