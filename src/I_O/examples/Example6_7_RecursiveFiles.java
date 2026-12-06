package I_O.examples;

import java.io.*;

public class Example6_7_RecursiveFiles {
    // Use on a normal directory tree without symbolic-link cycles.
    static void printBinFiles(File node) {
        if (node.isFile()) {
            if (node.getName().endsWith(".bin")) System.out.println(node.getPath());
        } else if (node.isDirectory()) {
            File[] children = node.listFiles();
            if (children == null) return;
            for (File child : children) printBinFiles(child);
        }
    }

    static long totalSize(File node) throws IOException {
        if (node.isFile()) return node.length();
        if (!node.isDirectory()) return 0;
        File[] children = node.listFiles();
        if (children == null) throw new IOException("Cannot list " + node);
        long total = 0;
        for (File child : children) total += totalSize(child);
        return total;
    }

    public static void main(String[] args) throws IOException {
        File root = new File("src/I_O/examples/demo-data/recursive");
        File nested = new File(root, "nested");
        nested.mkdirs();
        try (DataOutputStream out = new DataOutputStream(
                new FileOutputStream(new File(root, "a.bin")))) {
            out.writeInt(1);
        }
        try (DataOutputStream out = new DataOutputStream(
                new FileOutputStream(new File(nested, "b.bin")))) {
            out.writeDouble(2.0);
        }
        printBinFiles(root);
        System.out.println(totalSize(root)); // 12 in a clean demo directory
    }
}
