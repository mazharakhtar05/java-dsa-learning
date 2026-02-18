import java.util.Scanner;

/**
 * Problem: Count total words, vowels, consonants, digits, and spaces in a sentence.
 * Time Complexity: O(n) | Space Complexity: O(1)
 */
public class CountWordsAndSpaces {

    static void analyzeString(String str) {
        int spaces = 0, digits = 0, letters = 0;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch == ' ') {
                spaces++;
            } else if (Character.isDigit(ch)) {
                digits++;
            } else if (Character.isLetter(ch)) {
                letters++;
            }
        }

        String trimmed = str.trim();
        int words = trimmed.isEmpty() ? 0 : trimmed.split("\s+").length;

        System.out.println("Words: " + words);
        System.out.println("Letters: " + letters);
        System.out.println("Digits: " + digits);
        System.out.println("Spaces: " + spaces);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter sentence: ");
        String sentence = sc.nextLine();

        analyzeString(sentence);
        sc.close();
    }
}
