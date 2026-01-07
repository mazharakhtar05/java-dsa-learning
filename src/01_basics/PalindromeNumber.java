import java.util.Scanner;

/**
 * Problem: Check whether an integer is a palindrome (reads the same forward and backward).
 * Note: Negative numbers (e.g., -121) are not palindromes because of the '-' sign.
 * Time Complexity: O(log10(n))
 * Space Complexity: O(1)
 */
public class PalindromeNumber {

    static boolean isPalindrome(int num) {
        if (num < 0) {
            return false;
        }

        int original = num;
        int reversed = 0;

        while (num > 0) {
            int lastDigit = num % 10;
            reversed = reversed * 10 + lastDigit;
            num = num / 10;
        }

        return original == reversed;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int number = sc.nextInt();

        if (isPalindrome(number)) {
            System.out.println(number + " is a Palindrome number.");
        } else {
            System.out.println(number + " is NOT a Palindrome number.");
        }
        sc.close();
    }
}