package I_O.ask_mini;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class ask8_7 {
    public static void main(String[] args) throws IOException {
        String msg = "Καλημέρα Java";
        byte[] bytes = msg.getBytes(StandardCharsets.UTF_8);
        System.out.println();
        System.out.println("Χαρακτήρες: " + msg.length());
        System.out.println("Bytes (UTF-8): " + bytes.length);

        String decoded = new String(bytes, StandardCharsets.UTF_8);
        System.out.println(decoded); // Καλημέρα Java
    }
}
