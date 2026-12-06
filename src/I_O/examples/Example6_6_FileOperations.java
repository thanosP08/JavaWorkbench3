package I_O.examples;

import java.io.*;

public class Example6_6_FileOperations {
    public static void main(String[] args) throws IOException {
        File root = new File("src/I_O/examples/demo-data/file-operations");
        root.mkdirs();

        File single = new File(root, "single");
        System.out.println("mkdir: " + single.mkdir());
        File nested = new File(root, "a/b");
        System.out.println("mkdirs: " + nested.mkdirs());

        File file = new File(nested, "sample.bin");
        System.out.println("create: " + file.createNewFile());
        System.out.println("exists: " + file.exists());
        System.out.println("isFile: " + file.isFile());
        System.out.println("isDirectory: " + file.isDirectory());
        System.out.println("name: " + file.getName());
        System.out.println("parent: " + file.getParentFile());
        System.out.println("length: " + file.length());
        System.out.println("path: " + file.getPath());
        System.out.println("absolute? " + file.isAbsolute());
        System.out.println("absolute: " + file.getAbsolutePath());
        System.out.println("canonical: " + file.getCanonicalPath());

        System.out.println("delete nonempty folder: " + nested.delete()); // false
        System.out.println("delete file: " + file.delete());
        System.out.println("delete empty folder: " + nested.delete());
        // File methods return false when creation/deletion fails.
        // On repeated runs, mkdir/mkdirs may return false because paths already exist.
    }
}
