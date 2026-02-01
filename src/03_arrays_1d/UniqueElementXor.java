/**
 * Problem: Single Number (LeetCode 136) — find the unique element where every other appears twice.
 * Time Complexity: O(n) | Space Complexity: O(1)
 */
public class UniqueElementXor {

    static int uniqueElementInArray(int[] nums) {
        int xorSum = 0;
        for (int i : nums) {
            xorSum = xorSum ^ i;
        }
        return xorSum;
    }

    public static void main(String[] args) {
        int nums[] = {1, 2, 1, 2, 3};
        System.out.println(uniqueElementInArray(nums));
    }
}
