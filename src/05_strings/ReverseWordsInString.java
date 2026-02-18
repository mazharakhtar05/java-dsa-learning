import java.util.Scanner;

/**
 * Problem: Reverse Words in a String (LeetCode 151) — reverse word order while trimming extra spaces.
 * Time Complexity: O(n) | Space Complexity: O(n)
 */
public class ReverseWordsInString {

    static String reverseWords(String s) {
        String[] words = s.trim().split("\s+");
        StringBuilder sb = new StringBuilder();

        for (int i = words.length - 1; i >= 0; i--) {
            sb.append(words[i]);
            if (i > 0) {
                sb.append(" ");
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter sentence: ");
        String sentence = sc.nextLine();

        System.out.println("Reversed words: " + reverseWords(sentence));
        sc.close();
    }
}
