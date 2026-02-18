import java.util.Scanner;

/**
 * Problem: First Unique Character in a String (LeetCode 387) — find index of first non-repeating character.
 * Time Complexity: O(n) | Space Complexity: O(1) (fixed 256 ASCII array)
 */
public class FirstNonRepeatingCharacter {

    static int firstUniqueChar(String s) {
        int[] freq = new int[256];

        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i)]++;
        }

        for (int i = 0; i < s.length(); i++) {
            if (freq[s.charAt(i)] == 1) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string: ");
        String str = sc.nextLine();

        int idx = firstUniqueChar(str);
        if (idx != -1) {
            System.out.println("First non-repeating char: '" + str.charAt(idx) + "' at index " + idx);
        } else {
            System.out.println("No unique character found.");
        }
        sc.close();
    }
}
