/**
 * Problem: Calculate separate sums of positive and negative integers in an array.
 * Time Complexity: O(n) | Space Complexity: O(1)
 */
public class PositiveNegativeSum {

    static int[] sumOfInteger(int[] arr) {
        int posSum = 0;
        int negSum = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > 0) {
                posSum += arr[i];
            } else {
                negSum += arr[i];
            }
        }

        int ans[] = {posSum, negSum};
        return ans;
    }

    public static void main(String[] args) {
        int arr[] = {2, -3, -5, -7, 9};
        int ans[] = sumOfInteger(arr);
        System.out.println("Positive Sum: " + ans[0]);
        System.out.println("Negative Sum: " + ans[1]);
    }
}
