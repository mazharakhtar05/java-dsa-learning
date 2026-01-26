import java.util.HashMap;

/**
 * Problem: Find the first element (by earliest appearance) that occurs more than once.
 * Time Complexity: O(n) | Space Complexity: O(n)
 */
public class FirstRepeatingElement {

    static int firstRepeatingElement(int[] nums) {
        HashMap<Integer, Integer> freq = new HashMap<>();

        for (int i : nums) {
            freq.put(i, freq.getOrDefault(i, 0) + 1);
        }
        for (int i : nums) {
            if (freq.get(i) > 1) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int nums[] = {1, 2, 3, 4, 4, 5, 5, 6};
        System.out.println(firstRepeatingElement(nums));
    }
}
