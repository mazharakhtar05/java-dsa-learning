/**
 * Problem: Traverse a 2D array in row-major order and print all elements in a single line.
 * Time Complexity: O(m * n) | Space Complexity: O(1)
 */
public class Traversing2DArray {
    public static void main(String[] args) {
        int[][] array = {
                {1, 2, 4},
                {5, 6, 7},
                {8, 9, 1}
        };
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                System.out.print(array[i][j] + " ");
            }
        }
    }
}
