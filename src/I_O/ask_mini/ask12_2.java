package I_O.ask_mini;

import java.io.*;
import java.nio.file.*;

public class ask12_2 {

    static class UserSession implements Serializable {
        private String username;
        private transient String password;
        private transient int loginAttempts;
        static String appName = "MyApp v1";

        public UserSession(String username, String password, int loginAttempts) {
            this.username = username;
            this.password = password;
            this.loginAttempts = loginAttempts;
        }

        @Override
        public String toString() {
            return "Username: " + username +
                    "\nPassword: " + password +
                    "\nLogin attempts: " + loginAttempts +
                    "\nApp name: " + appName;
        }
    }

    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Path path = Path.of("src/I_O/ask_mini/filesmini/ask12_2.bin");
        UserSession user = new UserSession("alex", "secret123", 3);
        System.out.println(user);
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(path.toFile()))) {
            oos.writeObject(user);
        }catch (IOException e) {
            System.out.println("Error: "+ e.getMessage());
        }
        UserSession.appName = "MyApp v2";
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(path.toFile()))) {
            UserSession user2 = (UserSession) ois.readObject();
            System.out.println(user2);
        }catch (IOException e) {
            System.out.println("Error: "+ e.getMessage());
        }
    }
}