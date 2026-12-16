package I_O.ask_mini;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ask12_1 {
    static class Address implements Serializable {
        private String city;
        private int zip;

        public Address(String city, int zip) {
            this.city = city;
            this.zip = zip;
        }

        @Override
        public String toString() {
            return city + " (" + zip + ")";
        }
    }

    static class Profile implements Serializable {
        private String username;
        private Address address; // Πρέπει ΚΑΙ η Address να είναι Serializable!

        public Profile(String username, Address address) {
            this.username = username;
            this.address = address;
        }

        @Override
        public String toString() {
            return "Profile{user='" + username + "', address=" + address + "}";
        }
    }
    public static void main(String[] args) {
        Path path = Path.of("src/I_O/ask_mini/filesmini/ask12_1.bin");

        List<Profile> list = new ArrayList<>();
        list.add(new Profile("alex", new Address("Athens", 10557)));
        list.add(new Profile("maria", new Address("Thessaloniki", 54624)));
        list.add(new Profile("nikos", null));

        try (ObjectOutputStream oos = new ObjectOutputStream(
                new BufferedOutputStream(Files.newOutputStream(path)))) {
            oos.writeObject(list);

            oos.writeObject(list.subList(0, 2));//see the Error
            //oos.writeObject(new ArrayList<>(list.subList(0, 2)));//THE RIGHT ONE


        } catch (IOException  e) {
            System.out.println("Error: " + e);
        }

        try (ObjectInputStream ois = new ObjectInputStream(
                new BufferedInputStream(Files.newInputStream(path)))) {
            Object obj = ois.readObject();
            if (obj instanceof List<?> rawlist) {
                for (Object o : rawlist) {
                    System.out.println(o);
                }
            }
        }catch (IOException |ClassNotFoundException e){
            System.out.println("Error: " + e.getMessage());
        }
    }
}
