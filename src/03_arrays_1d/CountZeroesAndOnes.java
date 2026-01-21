/**
 * Problem: Count the total number of 0s and 1s in an array.
 * Time Complexity: O(n) | Space Complexity: O(1)
 */
public class CountZeroesAndOnes {

    static int[] countZeoresAndOne(int[] arr) {
        int Zeroes = 0;
        int Ones = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) {
                Zeroes += 1;
            } else if (arr[i] == 1) {
                Ones += 1;
            }
        }

        int ans[] = {Zeroes, Ones};
        return ans;
    }

    public static void main(String[] args) {
        int arr[] = {0, 1, 1, 0, 2, 3};
        int ans[] = countZeoresAndOne(arr);
        System.out.println("Zeroes: " + ans[0]);
        System.out.println("Ones: " + ans[1]);
    }
}
