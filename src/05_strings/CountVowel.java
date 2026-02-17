import java.util.Scanner;

/**
 * Problem: Count the total number of vowels (case-insensitive) in a string.
 * Time Complexity: O(n) | Space Complexity: O(1)
 */
public class CountVowel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter String: ");
        String sentence = sc.nextLine();

        int count = 0;

        for (int i = 0; i < sentence.length(); i++) {
            char ch = sentence.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i'
                    || ch == 'o' || ch == 'u'
                    || ch == 'A' || ch == 'E'
                    || ch == 'I' || ch == 'O' || ch == 'U') {
                count++;
            }
        }
        System.out.println("Vowel In The Sentence : " + count);
        sc.close();
    }
}
