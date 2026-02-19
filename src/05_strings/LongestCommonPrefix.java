import java.util.Arrays;

/**
 * Problem: Longest Common Prefix (LeetCode 14) — moved from ArrayDSAProblem.java.
 * Time Complexity: O(S) where S is sum of all characters | Space Complexity: O(1) auxiliary
 */
public class LongestCommonPrefix {

    static String[] longestCommonPrefix(String[] strings) {
        if (strings.length == 0) {
            return new String[]{""};
        }
        String prefixString = "";
        for (int i = 0; i < strings[0].length(); i++) {
            char currentChar = strings[0].charAt(i);

            for (int j = 1; j < strings.length; j++) {
                if (i >= strings[j].length() || strings[j].charAt(i) != currentChar) {
                    return new String[]{prefixString};
                }
            }
            prefixString = prefixString + currentChar;
        }

        return new String[]{prefixString};
    }

    public static void main(String[] args) {
        String[] strings = {"Flower", "Flow", "Flowing"};
        System.out.println(Arrays.toString(longestCommonPrefix(strings)));
    }
}
