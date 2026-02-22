import java.util.Arrays;

/**
 * Problem: Quick Sort — Divide and Conquer algorithm that partitions around a pivot element.
 * Time Complexity: O(n log n) average, O(n^2) worst | Space Complexity: O(log n) recursion stack
 */
public class QuickSort {

    static void quickSort(int[] nums, int low, int high) {
        if (low < high) {
            int pivotIdx = partition(nums, low, high);
            quickSort(nums, low, pivotIdx - 1);
            quickSort(nums, pivotIdx + 1, high);
        }
    }

    static int partition(int[] nums, int low, int high) {
        int pivot = nums[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (nums[j] <= pivot) {
                i++;
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
            }
        }

        int temp = nums[i + 1];
        nums[i + 1] = nums[high];
        nums[high] = temp;
        return i + 1;
    }

    public static void main(String[] args) {
        int[] nums = {10, 7, 8, 9, 1, 5};
        quickSort(nums, 0, nums.length - 1);
        System.out.println(Arrays.toString(nums));
    }
}
