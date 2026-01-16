/**
 * Problem: Calculate the sum of all elements in an array.
 * Time Complexity: O(n) | Space Complexity: O(1)
 */
public class SumOfArray {
    public static void main(String[] args) {
        int SumOfArr = 0;
        int[] array = {1, 2, 3, 4, 5};

        for (int i = 0; i < array.length; i++) {
            SumOfArr = SumOfArr + array[i];
        }

        System.out.println("Sum Of Array is " + SumOfArr);
    }
}
