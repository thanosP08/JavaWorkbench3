package I_O.ask_mini;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.Objects;
import java.util.Optional;

public final class ask13_2_a {

    private ask13_2_a() {}

    // Custom unchecked exception για όλα τα σφάλματα αποθήκευσης/ανάκτησης
    public static class FileStorageException extends RuntimeException {
        public FileStorageException(String message, Throwable cause) {
            super(message, cause);
        }
    }

    public static <T extends Serializable> void saveObject(Path path, T object) {
        Objects.requireNonNull(path, "path cannot be null");
        Objects.requireNonNull(object, "object cannot be null");

        try {
            if (path.getParent() != null) {
                Files.createDirectories(path.getParent());
            }
            try (ObjectOutputStream oos = new ObjectOutputStream(
                    new BufferedOutputStream(Files.newOutputStream(path)))) {
                oos.writeObject(object);
            }
        } catch (IOException e) {
            throw new FileStorageException("Failed to save object to: " + path, e);
        }
    }

    public static <T extends Serializable> Optional<T> loadObject(Path path, Class<T> type) {
        Objects.requireNonNull(path, "path cannot be null");
        Objects.requireNonNull(type, "type cannot be null");

        if (Files.notExists(path)) {
            return Optional.empty();
        }

        try (ObjectInputStream ois = new ObjectInputStream(
                new BufferedInputStream(Files.newInputStream(path)))) {

            ois.setObjectInputFilter(info -> {
                if (info.depth() > 10 || info.arrayLength() > 10_000) {
                    return ObjectInputFilter.Status.REJECTED;
                }
                Class<?> clazz = info.serialClass();
                if (clazz != null) {
                    if (clazz == type || clazz.isArray()) {
                        return ObjectInputFilter.Status.ALLOWED;
                    }
                    return ObjectInputFilter.Status.REJECTED;
                }
                return ObjectInputFilter.Status.UNDECIDED;
            });

            Object raw = ois.readObject();
            return Optional.of(type.cast(raw));

        } catch (NoSuchFileException e) {
            // Edge case: αν το αρχείο διαγράφηκε ανάμεσα στο Files.notExists() και το newInputStream()
            return Optional.empty();
        } catch (InvalidClassException | StreamCorruptedException | EOFException
                 | ClassNotFoundException | ClassCastException e) {
            throw new FileStorageException("Corrupted, incompatible, or invalid data in: " + path, e);
        } catch (IOException e) {
            throw new FileStorageException("I/O error while reading: " + path, e);
        }
    }

    public static <T extends Serializable> T loadOrDefault(Path path, Class<T> type, T defaultValue) {
        return loadObject(path, type).orElse(defaultValue);
    }
}