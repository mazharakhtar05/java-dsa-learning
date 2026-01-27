import java.util.HashMap;

/**
 * Problem: Find the mode (element with the highest frequency) in an array using a HashMap.
 * Time Complexity: O(n) | Space Complexity: O(n)
 */
public class ModeOfArray {

    static int getMode(int[] nums) {
        HashMap<Integer, Integer> freq = new HashMap<>();

        for (int i : nums) {
            freq.put(i, freq.getOrDefault(i, 0) + 1);
        }

        int maxFreq = -1;
        int maxFreqKey = -1;

        for (int key : freq.keySet()) {
            int currentKey = key;
            int currentKeyFrequency = freq.get(key);
            if (currentKeyFrequency > maxFreq) {
                maxFreq = currentKeyFrequency;
                maxFreqKey = currentKey;
            }
        }

        return maxFreqKey;
    }

    public static void main(String[] args) {
        int nums[] = {1, 1, 1, 2, 2, 3, 3, 3, 3, 4, 5, 5, 5, 4, 4, 4};
        System.out.println(getMode(nums));
    }
}
