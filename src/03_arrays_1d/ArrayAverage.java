/**
 * Problem: Compute the arithmetic mean (average) of array elements.
 * Time Complexity: O(n) | Space Complexity: O(1)
 */
public class ArrayAverage {

    static double getAverage(int[] arr) {
        int sum = 0;
        for (int i : arr) {
            sum += i;
        }

        int size = arr.length;
        double avg = (double) sum / size;
        return avg;
    }

    public static void main(String[] args) {
        int[] arr = {2, 4, 1, 3};
        System.out.println(getAverage(arr));
    }
}
