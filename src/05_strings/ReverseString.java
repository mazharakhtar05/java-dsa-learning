import java.util.Scanner;

/**
 * Problem: Reverse a string by iterating from the last index to 0.
 * Time Complexity: O(n^2) due to String concatenation | Space Complexity: O(n)
 */
public class ReverseString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Sting: ");
        String sentence = sc.nextLine();
        String reverseStr = "";

        for (int i = sentence.length() - 1; i >= 0; i--) {
            reverseStr = reverseStr + sentence.charAt(i);
        }
        System.out.println(reverseStr);
        sc.close();
    }
}
