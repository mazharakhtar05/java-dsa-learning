import java.util.Arrays;

/**
 * Problem: Rearrange array elements by alternating from left and right extremes (first, last, second, second-last...).
 * Time Complexity: O(n) | Space Complexity: O(n)
 */
public class ExtremeAlternateElements {

    static int[] extremeElementInAlternate(int[] nums) {
        int left = 0;
        int right = nums.length - 1;
        int index = 0;
        int[] newArray = new int[nums.length];

        while (left <= right) {
            newArray[index] = nums[left];
            index++;
            left++;

            if (left <= right) {
                newArray[index] = nums[right];
                index++;
                right--;
            }
        }
        return newArray;
    }

    public static void main(String[] args) {
        int nums[] = {1, 2, 3, 4, 5, 6};
        System.out.println(Arrays.toString(extremeElementInAlternate(nums)));
    }
}
