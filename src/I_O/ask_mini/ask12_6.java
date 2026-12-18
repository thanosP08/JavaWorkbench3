package I_O.ask_mini;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

public class ask12_6 {
    static class SafeData implements Serializable{
        @Serial private static final long serialVersionUID = 1L;
        String message;
        public SafeData(String message){
            this.message = message;
        }
    }
    static class EvilData implements Serializable {
        @Serial private static final long serialVersionUID = 1L;
        String payload;
        public EvilData(String payload){
            this.payload = payload;
        }
        private void readObject(ObjectInputStream stream) throws IOException, ClassNotFoundException {
            stream.defaultReadObject();
            System.out.println("EVIL EXECUTED!");
        }
    }
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Path path = Path.of("src/I_O/ask_mini/filesmini/ask12_6.bin");
        SafeData data = new SafeData("Hello");
        EvilData evilData = new EvilData("Boom");
        try(ObjectOutputStream oos = new ObjectOutputStream(
                new BufferedOutputStream(Files.newOutputStream(path)))) {
            oos.writeObject(data);
            oos.writeObject(evilData);
            System.out.println("Evil Data saved!");
        }
        ObjectInputFilter filter = ObjectInputFilter.Config.createFilter(
                "I_O.ask_mini.ask12_6$SafeData;maxdepth=5;maxrefs=100;maxarray=100;maxbytes=10000;!*"
        );
        //or
//        ois.setObjectInputFilter(info -> {
//            if (info.depth() > 5 || info.arrayLength() > 100) {
//                return ObjectInputFilter.Status.REJECTED;
//            }
//            Class<?> clazz = info.serialClass();
//            if (clazz != null) {
//                if (clazz == SafeData.class) {
//                    return ObjectInputFilter.Status.ALLOWED;
//                }
//                return ObjectInputFilter.Status.REJECTED;
//            }
//            return ObjectInputFilter.Status.UNDECIDED;
//        });
        try (ObjectInputStream ois = new ObjectInputStream(
                new BufferedInputStream(Files.newInputStream(path)))) {

            // Το βάζεις ΜΙΑ φορά πριν διαβάσεις οτιδήποτε
            ois.setObjectInputFilter(filter);

            // 1ο διάβασμα -> SafeData (περνάει κανονικά)
            Object obj1 = ois.readObject();
            System.out.println("Loaded 1: " + obj1);

            // 2ο διάβασμα -> EvilData (το κόβει το φίλτρο και πετάει InvalidClassException)
            Object obj2 = ois.readObject();
            System.out.println("Loaded 2: " + obj2); // Δεν θα εκτελεστεί ποτέ

        } catch (InvalidClassException e) {
            System.out.println("Blocked by filter: " + e.getMessage());
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error: " + e);
        }
    }
}
