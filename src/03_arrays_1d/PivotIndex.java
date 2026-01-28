/**
 * Problem: Find Pivot Index (LeetCode 724) — leftmost index where left sum equals right sum.
 * Fix Note: Defaulted 'found' to -1 (instead of 0) and added break to return the leftmost pivot.
 * Time Complexity: O(n) | Space Complexity: O(n)
 */
public class PivotIndex {

    static int returnPivotIndex(int[] nums) {
        int n = nums.length;
        int found = -1;
        int leftSum[] = new int[n];
        int rightSum[] = new int[n];

        leftSum[0] = nums[0];
        for (int i = 1; i < n; i++) {
            leftSum[i] = leftSum[i - 1] + nums[i];
        }

        rightSum[n - 1] = nums[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            rightSum[i] = rightSum[i + 1] + nums[i];
        }

        for (int i = 0; i < n; i++) {
            if (leftSum[i] == rightSum[i]) {
                found = i;
                break;
            }
        }

        return found;
    }

    public static void main(String[] args) {
        int nums[] = {1, 7, 3, 6, 5, 6};
        System.out.println(returnPivotIndex(nums));
    }
}
