import java.util.Arrays;

/**
 * Problem: Selection Sort — repeatedly select the minimum element from the unsorted portion and place it at the front.
 * Time Complexity: O(n^2) | Space Complexity: O(1)
 */
public class SelectionSort {

    static int[] selectionSort(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (nums[j] < nums[minIndex]) {
                    minIndex = j;
                }
            }
            int temp = nums[minIndex];
            nums[minIndex] = nums[i];
            nums[i] = temp;
        }
        return nums;
    }

    public static void main(String[] args) {
        int[] nums = {64, 25, 12, 22, 11};
        System.out.println(Arrays.toString(selectionSort(nums)));
    }
}
