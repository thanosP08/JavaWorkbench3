package I_O.ask_mini;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;

public class ask10_3 {

    static void save2DIntArray(Path path, int[][] matrix) throws IOException {
        try (DataOutputStream dos = new DataOutputStream(
                new BufferedOutputStream(Files.newOutputStream(path)))) {
            if (matrix == null) {
                dos.writeInt(-1);
                return;
            }
            dos.writeInt(matrix.length); // Πλήθος γραμμών
            for (int[] row : matrix) {
                if (row == null) {
                    dos.writeInt(-1); // Sentinel για null γραμμή
                } else {
                    dos.writeInt(row.length); // Μήκος τρέχουσας γραμμής
                    for (int val : row) {
                        dos.writeInt(val);
                    }
                }
            }
        }
    }

    static int[][] load2DIntArray(Path path) throws IOException {
        try (DataInputStream dis = new DataInputStream(
                new BufferedInputStream(Files.newInputStream(path)))) {
            int rows = dis.readInt();
            if (rows == -1) {
                return null;
            }
            int[][] matrix = new int[rows][]; // Δεσμεύουμε μόνο τις γραμμές
            for (int i = 0; i < rows; i++) {
                int cols = dis.readInt();
                if (cols == -1) {
                    matrix[i] = null;
                } else {
                    matrix[i] = new int[cols];
                    for (int j = 0; j < cols; j++) {
                        matrix[i][j] = dis.readInt();
                    }
                }
            }
            return matrix;
        }
    }

    public static void main(String[] args) throws IOException {
        Path path = Paths.get("src/I_O/ask_mini/filesmini/ask10_3.bin");
        int[][] data = {
                {1, 2, 3},
                {},
                null,
                {40, 50}
        };
        save2DIntArray(path,data);
        int[][] dataLoaded = load2DIntArray(path);
        if (dataLoaded == null) {
            System.out.println("null");
        }else {
            System.out.println(Arrays.deepToString(dataLoaded));
            for (int[] ints : dataLoaded) {
                if (ints == null) {
                    System.out.println("null");
                }else {
                    for (int anInt : ints) {
                        System.out.print(anInt + " ");
                    }
                }
            }
        }
    }
}
