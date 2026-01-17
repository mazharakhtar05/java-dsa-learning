/**
 * Problem: Find the minimum element in a 1D array.
 * Time Complexity: O(n) | Space Complexity: O(1)
 */
public class MinElement {
    public static void main(String[] args) {
        int[] array = {10, 45, 32, 67, 89};
        int MinElement = array[0];

        for (int i = 0; i < array.length; i++) {
            if (array[i] < MinElement) {
                MinElement = array[i];
            }
        }

        System.out.println(MinElement);
    }
}
