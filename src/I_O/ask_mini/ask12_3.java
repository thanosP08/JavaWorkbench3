package I_O.ask_mini;
//try - mode
import java.io.*;
import java.nio.file.*;

public class ask12_3 {

    static class GameSave implements Serializable {

        private static final long serialVersionUID = 1L;

        private String player;
        private int level;
        //private int score;

        public GameSave(String player, int level) {
            this.player = player;
            //this.score = level;
            this.level = level;
        }

        @Override
        public String toString() {
            return "Player: " + player + ", Level: " + level; //score h level
        }
    }

    public static void main(String[] args)
            throws IOException, ClassNotFoundException {

        Path path = Path.of("src/I_O/ask_mini/filesmini/ask12_3.bin");

        GameSave game = new GameSave("Alex", 15);

//        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(path.toFile()));
//        oos.writeObject(game);
//        oos.close();
        try(ObjectInputStream ois = new ObjectInputStream(Files.newInputStream(path))) {
            game = (GameSave) ois.readObject();
            System.out.println(game);
        }catch(IOException ioe){
            System.out.println("Error: "+ ioe);
        }
    }
}