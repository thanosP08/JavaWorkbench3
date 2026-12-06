package I_O.examples;

import java.io.*;

public class Example4_2_HeaderAndValidation {
    static void inspect(File file) throws IOException {
        try (DataInputStream in = new DataInputStream(new FileInputStream(file))) {
            int count = in.readInt(); // header: number of records
            if (count < 0 || count > 1000) {
                throw new IOException("Invalid record count");
            }

            for (int i = 0; i < count; i++) {
                String name = in.readUTF();
                int score = in.readInt();
                if (name.isEmpty() || score < 0 || score > 100) {
                    throw new IOException("Invalid record at index " + i);
                }
                System.out.println(name + ": " + score);
            }

            if (in.read() != -1) {
                throw new IOException("Unexpected trailing data");
            }
            System.out.println("Valid file");
        } catch (EOFException e) {
            System.out.println("Invalid file: missing data");
        }
    }

    public static void main(String[] args) throws IOException {
        File dir = new File("src/I_O/examples/demo-data/header");
        dir.mkdirs();
        File file = new File(dir, "scores.bin");

        for (int scenario = 0; scenario < 4; scenario++) {
            try (DataOutputStream out = new DataOutputStream(new FileOutputStream(file))) {
                out.writeInt(scenario == 1 ? 2 : 1);
                out.writeUTF("Alex");
                out.writeInt(scenario == 3 ? 101 : 90);
                if (scenario == 2) out.write(7);
            }
            try {
                inspect(file);
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }
        // Scenarios: valid, incomplete, extra byte, invalid score.
    }
}
