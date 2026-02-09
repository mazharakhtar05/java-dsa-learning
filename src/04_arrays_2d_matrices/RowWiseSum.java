import java.util.ArrayList;
import java.util.List;

/**
 * Problem: Calculate the sum of each row in a 2D matrix (both direct print and List<Integer> helper).
 * Merged from RowWiseSum.java and Array2DProblems.rowSum().
 * Time Complexity: O(m * n) | Space Complexity: O(m)
 */
public class RowWiseSum {

    static List<Integer> rowSum(int[][] nums) {
        List<Integer> result = new ArrayList<>();

        int m = nums.length;
        int n = nums[0].length;

        for (int row = 0; row < m; row++) {
            int sum = 0;
            for (int col = 0; col < n; col++) {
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

        for (int i = 0; i < array.length; i++) {
            int RowWiseSum = 0;
            for (int j = 0; j < array[i].length; j++) {
                RowWiseSum = RowWiseSum + array[i][j];
            }
            System.out.println("Row " + i + " Sum " + RowWiseSum);
        }

        int[][] num = {{1, 2, 3}, {4, 5, 6}};
        System.out.println("Row Sums List: " + rowSum(num));
    }
}
