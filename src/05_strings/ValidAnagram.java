import java.util.Scanner;

/**
 * Problem: Valid Anagram (LeetCode 242) — check if two lowercase strings are anagrams using a frequency array.
 * Time Complexity: O(n) | Space Complexity: O(1) (fixed 26-size array)
 */
public class ValidAnagram {

    static boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
            freq[t.charAt(i) - 'a']--;
        }

        for (int count : freq) {
            if (count != 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first lowercase string: ");
        String s1 = sc.nextLine();
        System.out.print("Enter second lowercase string: ");
        String s2 = sc.nextLine();

        System.out.println(isAnagram(s1, s2) ? "Anagram" : "Not an Anagram");
        sc.close();
    }
}
