/**
 * Problem: Find the maximum element in a 2D matrix.
 * Time Complexity: O(m * n) | Space Complexity: O(1)
 */
public class MaxElement2DArray {
    public static void main(String[] args) {
        int[][] array = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        int MaxElement = array[0][0];
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                if (array[i][j] > MaxElement) {
                    MaxElement = array[i][j];
                }
            }
        }
        System.out.println(MaxElement);
    }
}
