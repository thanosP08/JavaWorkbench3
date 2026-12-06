package I_O.examples;

import java.io.IOException;
import java.nio.file.*;

public class Example7_8_Exceptions {
    public static void main(String[] args) throws IOException {
        Path root = Path.of("src/I_O/examples/demo-data/exceptions");
        Files.createDirectories(root);
        Path existing = root.resolve("existing.bin");
        if (!Files.exists(existing)) Files.createFile(existing);

        for (int scenario = 0; scenario < 3; scenario++) {
            try {
                if (scenario == 0) Files.createFile(existing);
                if (scenario == 1) Files.size(root.resolve("missing.bin"));
                if (scenario == 2) Files.delete(root);
            } catch (FileAlreadyExistsException e) {
                System.out.println("Already exists: " + e.getFile());
            } catch (NoSuchFileException e) {
                System.out.println("Missing: " + e.getFile());
            } catch (DirectoryNotEmptyException e) {
                System.out.println("Directory not empty: " + e.getFile());
            } catch (AccessDeniedException e) {
                System.out.println("Permission denied: " + e.getFile());
            } catch (IOException e) {
                System.out.println("Other I/O error: " + e.getMessage());
            }
        }
        // AccessDeniedException depends on OS permissions, not forced here.
        // Specific exceptions must precede the general IOException catch.
    }
}
