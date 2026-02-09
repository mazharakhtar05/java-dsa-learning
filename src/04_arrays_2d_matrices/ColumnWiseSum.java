import java.util.ArrayList;
import java.util.List;

/**
 * Problem: Calculate the sum of each column in a 2D matrix (both direct print and List<Integer> helper).
 * Merged from ColumnWiseSum.java and Array2DProblems.columnSum().
 * Time Complexity: O(m * n) | Space Complexity: O(n)
 */
public class ColumnWiseSum {

    static List<Integer> columnSum(int[][] nums) {
        List<Integer> result = new ArrayList<>();

        int m = nums.length;
        int n = nums[0].length;

        for (int col = 0; col < n; col++) {
            int sum = 0;
            for (int row = 0; row < m; row++) {
                int value = nums[row][col];
                sum = sum + value;
            }
            result.add(sum);
        }
        return result;
    }

    public static void main(String[] args) {
        int[][] array = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

        for (int j = 0; j < array[0].length; j++) {
            int ColumnWiseSum = 0;
            for (int i = 0; i < array.length; i++) {
                ColumnWiseSum += array[i][j];
            }
            System.out.println("Column " + j + " Sum " + ColumnWiseSum);
        }

        int[][] num = {{1, 2, 3}, {4, 5, 6}};
        System.out.println("Column Sums List: " + columnSum(num));
    }
}
