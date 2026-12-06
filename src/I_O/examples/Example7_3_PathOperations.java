package I_O.examples;

import java.nio.file.Path;

public class Example7_3_PathOperations {
    public static void main(String[] args) {
        Path base = Path.of("src/I_O/examples");
        Path target = base.resolve("demo-data/../sample.bin").normalize();

        System.out.println(target.getFileName()); // sample.bin
        System.out.println(target.getParent());
        System.out.println(target.getNameCount()); // 4
        System.out.println(target.getName(0)); // src
        System.out.println(target.isAbsolute()); // false
        System.out.println(target.toAbsolutePath());
        System.out.println(target.toString());
        System.out.println(base.relativize(target)); // sample.bin
        System.out.println(target.relativize(base)); // ..
        // normalize is lexical: it does not check whether files exist.
        // resolve with an absolute right-hand path returns that absolute path.
        // relativize needs compatible paths (both absolute or both relative).
    }
}
