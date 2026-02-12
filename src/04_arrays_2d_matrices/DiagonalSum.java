/**
 * Problem: Matrix Diagonal Sum (LeetCode 1572) — sum of primary and secondary diagonals without double-counting center.
 * Time Complexity: O(n) | Space Complexity: O(1)
 */
public class DiagonalSum {

    static int diagonalSum(int[][] mat) {
        int n = mat.length;
        int sum = 0;

        for (int i = 0; i < n; i++) {
            sum += mat[i][i]; // Primary diagonal
            if (i != n - 1 - i) {
                sum += mat[i][n - 1 - i]; // Secondary diagonal (avoid double-counting center)
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        System.out.println("Diagonal Sum: " + diagonalSum(matrix));
    }
}
