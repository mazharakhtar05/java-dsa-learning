/**
 * Problem: Print the transpose of a 2D matrix (rows swapped with columns).
 * Time Complexity: O(m * n) | Space Complexity: O(1)
 */
public class TransposeMatrix {
    public static void main(String[] args) {
        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6}
        };

        for (int j = 0; j < matrix[0].length; j++) {
            for (int i = 0; i < matrix.length; i++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
}
