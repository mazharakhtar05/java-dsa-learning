import java.util.ArrayList;
import java.util.List;

/**
 * Problem: Find All Numbers Disappeared in an Array (LeetCode 448) using cyclic index negation.
 * Time Complexity: O(n) | Space Complexity: O(1) auxiliary
 */
public class FindDisappearedNumbers {

    static List<Integer> findDisappearedNumbers(int[] nums) {
        List<Integer> ans = new ArrayList<>();

        int n = nums.length;
        for (int i = 0; i < n; i++) {
            int value = Math.abs(nums[i]);
            int position = value - 1;

            if (nums[position] > 0) {
                nums[position] = -nums[position];
            }
        }

        for (int i = 0; i < n; i++) {
            if (nums[i] > 0) {
                ans.add(i + 1);
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        int nums[] = {1, 2, 2, 4, 5};
        System.out.println(findDisappearedNumbers(nums));
    }
}
