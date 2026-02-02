/**
 * Problem: Maximum Subarray Sum (LeetCode 53) using Kadane's Algorithm.
 * Time Complexity: O(n) | Space Complexity: O(1)
 */
public class MaximumSubarrayKadane {

    static int maximumSubArray(int[] nums) {
        int sum = 0;
        int maxSum = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            sum = sum + nums[i];
            maxSum = Math.max(maxSum, sum);

            if (sum < 0)
                sum = 0;
        }
        return maxSum;
    }

    public static void main(String[] args) {
        int nums[] = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println(maximumSubArray(nums));
    }
}
