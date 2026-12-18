package I_O.ask_mini;
//Error ask
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

public class ask12_5_a {
    static class BankAccount implements Serializable {
        private static final long serialVersionUID = 1L;
        private String owner;
        private double balance;
        private transient String status;

        public BankAccount(String owner, double balance) {
            this.owner = owner;
            if (balance < 0) {
                throw new IllegalArgumentException("balance cannot be negative");
            }
            this.balance = balance;
            this.status = balance >= 1000?"VIP":"STANDARD";
        }
        @Serial
        private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
            in.defaultReadObject();
            if (balance < 0) {throw new InvalidObjectException("Negative balance");}
            this.status = balance >= 1000 ? "VIP" : "STANDARD";
        }

    }
    static class Entity{
        protected int id;
        Entity(int id){
            this.id = id;
        }
        //protected Entity() { this.id = -1; System.out.println("Entity no-arg called!"); }
    }
    static class Hero extends Entity implements Serializable{
        @Serial
        private static final long serialVersionUID = 1L;
        String name;

        Hero(int id,String name) {
            super(id);
            this.name = name;
        }
        @Override
        public String toString() {
            return "[name="+name+"|id="+id+"]";
        }
    }
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Path path =  Path.of("src/I_O/ask_mini/filesmini/ask12_5_a.bin");
        //TEST1
        BankAccount account = new BankAccount("Alex", 1500);

        try (ObjectOutputStream oos = new ObjectOutputStream(
                new BufferedOutputStream(Files.newOutputStream(path)))) {
            oos.writeObject(account);
        }

        try (ObjectInputStream ois = new ObjectInputStream(
                new BufferedInputStream(Files.newInputStream(path)))) {

            BankAccount loaded = (BankAccount) ois.readObject();

            System.out.println(loaded.owner);
            System.out.println(loaded.balance);
            System.out.println(loaded.status);
        }
        //TEST2
        Hero hero = new Hero(7, "Arthur");
        try(ObjectOutputStream oos = new ObjectOutputStream(
                new BufferedOutputStream(Files.newOutputStream(path)))){
            oos.writeObject(hero);
        }catch (InvalidClassException e){
            System.out.println(e.getMessage());
        }

        try(ObjectInputStream ois = new ObjectInputStream(
                new BufferedInputStream(Files.newInputStream(path)))){
            Object obj = ois.readObject();
            System.out.println(obj);
        }catch (InvalidClassException e){
            System.out.println("Error: "+e);
        }
    }
}
