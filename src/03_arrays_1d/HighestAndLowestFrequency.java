import java.util.Arrays;
import java.util.HashMap;

/**
 * Problem: Find the elements with the highest and lowest frequencies in an array.
 * Time Complexity: O(n) | Space Complexity: O(n)
 */
public class HighestAndLowestFrequency {

    static int[] getHighestLowestFreq(int nums[]) {
        HashMap<Integer, Integer> freq = new HashMap<>();

        for (int i : nums) {
            freq.put(i, freq.getOrDefault(i, 0) + 1);
        }

        int highestFreq = Integer.MIN_VALUE;
        int highestNum = -1;

        for (int key : freq.keySet()) {
            int currentKey = key;
            int currentFreq = freq.get(key);
            if (currentFreq > highestFreq) {
                highestFreq = currentFreq;
                highestNum = currentKey;
            }
        }

        int lowestFreq = Integer.MAX_VALUE;
        int lowestNum = -1;

        for (int key : freq.keySet()) {
            int currentKey = key;
            int currentFreq = freq.get(key);
            if (currentFreq < lowestFreq) {
                lowestFreq = currentFreq;
                lowestNum = currentKey;
            }
        }

        int ans[] = {highestNum, lowestNum};
        return ans;
    }

    public static void main(String[] args) {
        int nums[] = {1, 2, 3, 1, 2, 3, 1, 2, 3, 3, 3, 4, 4};
        System.out.println(Arrays.toString(getHighestLowestFreq(nums)));
    }
}
