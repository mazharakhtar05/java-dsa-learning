import java.util.Arrays;

/**
 * Problem: Segregate 0s on the left and 1s on the right in-place using two pointers.
 * Time Complexity: O(n) | Space Complexity: O(1)
 */
public class SortZeroesAndOnes {

    static int[] sortArray0s1s(int[] nums) {
        int n = nums.length;

        int i = 0;
        int j = n - 1;

        while (i < j) {
            if (nums[i] == 1 && nums[j] == 0) {
                nums[i] = 0;
                nums[j] = 1;
            }
            if (nums[i] == 0) {
                i++;
            }
            if (nums[j] == 1) {
                j--;
            }
        }
        return nums;
    }

    public static void main(String[] args) {
        int nums[] = {0, 1, 0, 1, 0, 1, 0, 1, 1, 1, 0};
        System.out.println(Arrays.toString(sortArray0s1s(nums)));
    }
}
