/**
 * Problem: Missing Number in range [0, n] (LeetCode 268) using bitwise XOR.
 * Time Complexity: O(n) | Space Complexity: O(1)
 */
public class MissingNumberXor {

    static int missingNumber(int[] nums) {
        int xorSum = 0;
        for (int i : nums) {
            xorSum = xorSum ^ i;
        }

        int n = nums.length;
        for (int i = 0; i <= n; i++) {
            xorSum = xorSum ^ i;
        }

        return xorSum;
    }

    public static void main(String[] args) {
        int nums[] = {10, 9, 14, 11, 15, 13, 12, 6, 7, 8, 3, 2, 1, 0, 4};
        System.out.println(missingNumber(nums));
    }
}
