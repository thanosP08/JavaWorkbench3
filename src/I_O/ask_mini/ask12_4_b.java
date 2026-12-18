package I_O.ask_mini;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

public class ask12_4_b {
    static class Team implements Serializable {
        String name;
        public  Team(String name) {
            this.name=name;
        }
        @Override
        public String toString() {
            return name;
        }
    }
    static class Player implements Serializable {
        String username;
        Team team;
        public Player(String username, Team team) {
            this.username = username;
            this.team = team;
        }
        @Override
        public String toString() {
            return "Player [username=" + username + ", team=" + team + "]";
        }
    }
    public static void main(String[] args) throws IOException {
        Path path = Path.of("src/I_O/ask_mini/filesmini/ask12_4_b.bin");
        Team t1 = new Team("Red");
        Player p1 = new Player("P1",t1);
        Player p2 = new Player("P2",t1);

        try(ObjectOutputStream oos = new ObjectOutputStream(
                new BufferedOutputStream(Files.newOutputStream(path)))) {
            oos.writeObject(p1);
            oos.writeObject(p2);
        }

        try(ObjectInputStream ois = new ObjectInputStream(
                new BufferedInputStream(Files.newInputStream(path)))) {
            Player b =(Player)ois.readObject();
            Player a = (Player)ois.readObject();
            System.out.println(a.team==b.team);
            a.team.name = "Blue";
            System.out.println(b.team.name);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
        Team t2 = new Team("Alpha");
        Player p3 = new Player("Alex", t2);
        try(ObjectOutputStream oos = new ObjectOutputStream(
                new BufferedOutputStream(Files.newOutputStream(path)))) {
            oos.writeUnshared(p3);
            p3.username = "Nikos"; // Θα περάσει στο p_2
            t2.name = "Omega";     // Θα χαθεί (θα μείνει "Alpha") λόγω handle cache!
            oos.writeObject(p3);
            oos.writeObject(p3);
        }
        try(ObjectInputStream ois = new ObjectInputStream(
                new BufferedInputStream(Files.newInputStream(path)))) {
            Player p_1 =(Player)ois.readUnshared();
            System.out.println(p_1);
            Player p_2 =(Player)ois.readObject();
            System.out.println(p_2);
            Player p_3 = (Player)ois.readUnshared();
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }catch (InvalidObjectException e){
            System.out.println("Error: "+e);
        }

    }
}
