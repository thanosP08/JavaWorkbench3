package I_O.new_ask;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ask2 {
    public static boolean createFile(Path path) throws IOException {
        if (Files.isDirectory(path)) {
            throw new IOException("Path is already a directory");
        }
        if (Files.isRegularFile(path)) {
            return false;
        }
        if (path.getParent() != null) {
            Files.createDirectories(path.getParent());
        }
        Files.createFile(path);
        return true;
    }

    public static boolean createDirectory(Path path) throws IOException {
        if (Files.isRegularFile(path)) {
            throw new IOException("Path is already a RegularFile");
        }
        if (Files.isDirectory(path)) {
            return false;
        }
        if (path.getParent() != null) {
            Files.createDirectories(path.getParent());
        }
        Files.createDirectory(path);
        return true;

    }

    public static long copyFile(Path source, Path destination) throws IOException {

        if (!Files.isRegularFile(source)) {
            throw new IOException("Invalid source file");
        }
        if (destination.getParent() != null) {
            Files.createDirectories(destination.getParent());
        }
        if (Files.exists(destination) && Files.isSameFile(source, destination)) {
            throw new IOException("Source and destination are the same file");
        }
        long bytes = 0;
        try (InputStream in = new FileInputStream(source.toFile());
             OutputStream out = new FileOutputStream(destination.toFile())) {

            int current;

            while ((current = in.read()) != -1) {
                out.write(current);
                bytes++;
            }
        }
        return bytes;
    }

    public static List<Path> findFiles(Path folder, int maxDepth) throws IOException {
        if (maxDepth < 0) {
            throw new IllegalArgumentException("Negative depth");
        }

        if (!Files.isDirectory(folder)) {
            throw new IOException("Invalid directory: " + folder);
        }

        ArrayList<Path> files = new ArrayList<>();
        recursion1(folder, maxDepth, files);
        return files;
    }

    private static void recursion1(Path path, int maxDepth, List<Path> files)
            throws IOException {

        if (maxDepth == 0) {
            return;
        }

        File[] children = path.toFile().listFiles();

        if (children == null) {
            throw new IOException("Cannot access directory: " + path);
        }

        for (File file : children) {
            if (file.isFile()) {
                files.add(file.toPath());
            } else if (file.isDirectory()) {
                recursion1(file.toPath(), maxDepth - 1, files);
            }
        }
    }

    public static List<Path> findByExtension(Path folder, String extension, int maxDepth) throws IOException {
        if (maxDepth < 0) {
            throw new IllegalArgumentException("Negative depth");
        }

        if (!Files.isDirectory(folder)) {
            throw new IOException("Invalid directory: " + folder);
        }

        ArrayList<Path> files = new ArrayList<>();
        recursion2(folder, maxDepth,extension,files);
        return files;
    }

    private static void recursion2(Path path, int maxDepth, String extension,List<Path> files) throws IOException {
        if (maxDepth == 0) {
            return;
        }

        File[] children = path.toFile().listFiles();
        if (children == null) {
            throw new IOException("Cannot access directory: " + path);
        }

        for (File file : children) {
            if (file.isFile() && file.getPath().endsWith(extension)) {
                files.add(file.toPath());
            } else if (file.isDirectory()) {
                recursion2(file.toPath(), maxDepth - 1, extension,files);
            }
        }

    }

    public static long sizeFinder(Path path, int maxDepth) throws IOException {
        if (maxDepth == 0) {
            return 0;
        }
        File[] children = path.toFile().listFiles();
        if (children == null) {
            throw new IOException("Cannot access directory: " + path);
        }
        long size = 0;
        for (File file : children) {
            if (file.isFile()) {
                size += Files.size(file.toPath());
            } else if (file.isDirectory()) {
                size+= sizeFinder(file.toPath(), maxDepth - 1);
            }
        }
        return size;
    }

    public static long totalSize(Path folder, int maxDepth) throws IOException {
        if  (maxDepth < 0) {
            throw new IllegalArgumentException("Negative depth");
        }
        if (!Files.isDirectory(folder)) {
            throw new IOException("Invalid directory: " + folder);
        }
        return sizeFinder(folder,maxDepth);
    }


    public static void main(String[] args) {
        Path path = Path.of("src/I_O/files/backup/2026");
        try {
            List<Path> l = findFiles(path,3);
            System.out.println(l);
        } catch (IOException e) {
            System.out.println("error: " + e.getMessage());
        }

        try {
            List<Path> l1 = findByExtension(path,".bin",3);
            List<Path> l2 = findByExtension(path,".js",3);
            System.out.println(l1);
            System.out.println(l2);
        } catch (IOException e) {
            System.out.println("error: " + e.getMessage());
        }

        try {
            System.out.println(totalSize(path,3));
        } catch (IOException e) {
            System.out.println("error: " + e.getMessage());
        }
    }
}
