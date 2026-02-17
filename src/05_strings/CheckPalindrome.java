import java.util.Scanner;

/**
 * Problem: Check whether a string is a palindrome (case-insensitive).
 * Time Complexity: O(n^2) | Space Complexity: O(n)
 */
public class CheckPalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string: ");
        String sentence = sc.nextLine();
        String reverseStr = "";

        for (int i = sentence.length() - 1; i >= 0; i--) {
            reverseStr = reverseStr + sentence.charAt(i);
        }

        if (reverseStr.equalsIgnoreCase(sentence)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not a Palindrome");
        }
        sc.close();
    }
}
