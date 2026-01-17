/**
 * Problem: Find the maximum element in a 1D array.
 * Time Complexity: O(n) | Space Complexity: O(1)
 */
public class MaxElement {
    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5};
        int MaxElement = array[0];

        for (int i = 0; i < array.length; i++) {
            if (MaxElement < array[i]) {
                MaxElement = array[i];
            }
        }

        System.out.println(MaxElement);
    }
}
