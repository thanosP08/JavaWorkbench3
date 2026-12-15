package I_O.ask_mini;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class ask9_7 {
    public static void appendRecord(Path path, int id, String name, double score) {
        try (DataOutputStream dos = new DataOutputStream(
                new BufferedOutputStream(Files.newOutputStream(
                        path, StandardOpenOption.CREATE, StandardOpenOption.APPEND)))) {
            dos.writeInt(id);
            dos.writeUTF(name);
            dos.writeDouble(score);
            dos.flush();
        } catch (IOException e) {
            System.err.println("Error in appendRecord: " + e.getMessage());
        }
    }
    public static void readAllRecords(Path path) {
        try(DataInputStream dis = new DataInputStream(new BufferedInputStream(Files.newInputStream(path)))) {
            while (true) {
                int id = dis.readInt();
                String name = dis.readUTF();
                double score = dis.readDouble();
                System.out.println(id + " " + name + " " + score);
            }
        }catch (EOFException _) {

        }catch (IOException e){
            System.err.println("Error in readAllRecords: " + e.getMessage());
        }
    }
    public static void main(String[] args) throws IOException {
        Path path = Path.of("src/I_O/ask_mini/filesmini/ask9_7.bin");
        Files.deleteIfExists(path);
        appendRecord(path,1, "Alex", 95.5);
        appendRecord(path,2, "Maria", 88.0);
        readAllRecords(path);
    }
}
