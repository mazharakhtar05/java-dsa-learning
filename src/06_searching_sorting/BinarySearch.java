/**
 * Problem: Binary Search (LeetCode 704) — search a sorted array in logarithmic time by halving the search space.
 * Time Complexity: O(log n) | Space Complexity: O(1)
 */
public class BinarySearch {

    static int binarySearch(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] nums = {2, 5, 8, 12, 16, 23, 38, 56, 72, 91};
        int target = 23;
        int index = binarySearch(nums, target);
        System.out.println(index != -1 ? "Found at index: " + index : "Element Not Found");
    }
}
