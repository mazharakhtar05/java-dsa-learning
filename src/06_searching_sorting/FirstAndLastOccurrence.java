import java.util.Arrays;

/**
 * Problem: Find First and Last Position of Element in Sorted Array (LeetCode 34) using Binary Search.
 * Time Complexity: O(log n) | Space Complexity: O(1)
 */
public class FirstAndLastOccurrence {

    static int findBound(int[] nums, int target, boolean findFirst) {
        int left = 0, right = nums.length - 1;
        int ans = -1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                ans = mid;
                if (findFirst) {
                    right = mid - 1; // Keep searching left half
                } else {
                    left = mid + 1;  // Keep searching right half
                }
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] nums = {5, 7, 7, 8, 8, 10};
        int target = 8;
        int[] range = {findBound(nums, target, true), findBound(nums, target, false)};
        System.out.println(Arrays.toString(range));
    }
}
