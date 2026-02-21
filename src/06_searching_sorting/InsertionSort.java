import java.util.Arrays;

/**
 * Problem: Insertion Sort — build the sorted array one element at a time by shifting larger elements right.
 * Time Complexity: O(n^2) worst/average, O(n) best | Space Complexity: O(1)
 */
public class InsertionSort {

    static int[] insertionSort(int[] nums) {
        int n = nums.length;
        for (int i = 1; i < n; i++) {
            int key = nums[i];
            int j = i - 1;

            while (j >= 0 && nums[j] > key) {
                nums[j + 1] = nums[j];
                j--;
            }
            nums[j + 1] = key;
        }
        return nums;
    }

    public static void main(String[] args) {
        int[] nums = {12, 11, 13, 5, 6};
        System.out.println(Arrays.toString(insertionSort(nums)));
    }
}
