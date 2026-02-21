import java.util.Arrays;

/**
 * Problem: Bubble Sort (renamed from Sorting.java) — repeatedly swap adjacent out-of-order elements.
 * Time Complexity: O(n^2) | Space Complexity: O(1)
 */
public class BubbleSort {

    static int[] bubbleSort(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (nums[j] > nums[j + 1]) {
                    int temp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = temp;
                }
            }
        }
        return nums;
    }

    public static void main(String[] args) {
        int nums[] = {1, 4, 3, 5};
        System.out.println(Arrays.toString(bubbleSort(nums)));
    }
}
