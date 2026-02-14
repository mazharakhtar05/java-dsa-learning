/**
 * Problem: Print a 2D matrix in column-wise wave order (even columns top-to-bottom, odd columns bottom-to-top).
 * Time Complexity: O(m * n) | Space Complexity: O(1)
 */
public class WavePrintMatrix {

    static void wavePrint(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        for (int col = 0; col < cols; col++) {
            if (col % 2 == 0) {
                for (int row = 0; row < rows; row++) {
                    System.out.print(matrix[row][col] + " ");
                }
            } else {
                for (int row = rows - 1; row >= 0; row--) {
                    System.out.print(matrix[row][col] + " ");
                }
            }
        }
    }

    public static void main(String[] args) {
        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        wavePrint(matrix);
    }
}
