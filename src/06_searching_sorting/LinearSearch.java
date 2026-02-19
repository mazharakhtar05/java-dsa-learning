/**
 * Problem: Linear Search — sequentially check each element until the target is found.
 * Fix Note: Changed 'if (count == 1)' to 'if (count >= 1)' so duplicate occurrences still report found.
 * Time Complexity: O(n) | Space Complexity: O(1)
 */
public class LinearSearch {
    public static void main(String[] args) {
        int[] array = {19, 22, 30, 23, 45, 56};
        int TargetElement = 22;
        int count = 0;

        for (int i = 0; i < array.length; i++) {
            if (array[i] == TargetElement) {
                count++;
            }
        }

        if (count >= 1) {
            System.out.println("Element Found ");
        } else {
            System.out.println("Element Not Found ");
        }
    }
}
