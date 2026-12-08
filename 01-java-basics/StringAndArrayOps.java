import java.util.Arrays;

public class StringAndArrayOps {
    public static int[] minAndMax(int[] arr) {
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Array must not be empty");
        }
        int min = arr[0];
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] < min) min = arr[i];
            if (arr[i] > max) max = arr[i];
        }
        return new int[]{min, max};
    }

    public static String reverseWithBuilder(String input) {
        if (input == null) {
            return "";
        }
        return new StringBuilder(input).reverse().toString();
    }

    public static int[][] transposeMatrix(int[][] matrix) {
        if (matrix == null || matrix.length == 0 || matrix[0].length == 0) {
            throw new IllegalArgumentException("Matrix must be non-empty");
        }
        int rows = matrix.length;
        int cols = matrix[0].length;
        int[][] out = new int[cols][rows];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                out[c][r] = matrix[r][c];
            }
        }
        return out;
    }

    public static void main(String[] args) {
        int[] sample = {18, 4, 29, 7, 15};
        System.out.println("Min/Max: " + Arrays.toString(minAndMax(sample)));
        System.out.println("Reversed: " + reverseWithBuilder("Java Core"));
        int[][] m = {{1, 2, 3}, {4, 5, 6}};
        System.out.println("Transposed row 0: " + Arrays.toString(transposeMatrix(m)[0]));
    }
}
