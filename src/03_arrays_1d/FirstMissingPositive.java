/**
 * Problem: First Missing Positive (LeetCode 41) — find the smallest missing positive integer (>= 1).
 * Fix Note: Fixed out-of-bounds print loop and updated scan after sorting to track expected positive = 1.
 * Time Complexity: O(n^2) | Space Complexity: O(1)
 */
public class FirstMissingPositive {

    static int firstMissingPositive(int[] nums) {
        int n = nums.length;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (nums[i] > nums[j]) {
                    int temp = nums[i];
                    nums[i] = nums[j];
                    nums[j] = temp;
                }
            }
        }

        int expected = 1;
        for (int i = 0; i < n; i++) {
            if (nums[i] == expected) {
                expected++;
            }
        }

        return expected;
    }

    public static void main(String[] args) {
        int nums[] = {1, 3, 0};
        System.out.println(firstMissingPositive(nums));
    }
}
