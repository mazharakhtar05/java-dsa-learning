
import java.util.Scanner;

/**
 * Problem: Reverse the digits of a given integer.
 * Example: 1234 -> 4321, -560 -> -65
 * Time Complexity: O(log10(n))
 * Space Complexity: O(1)
 */
public class ReverseNumber {

    static int reverse(int num) {
        int reversed = 0;

        while (num != 0) {
            int lastDigit = num % 10;          // Extract last digit
            reversed = reversed * 10 + lastDigit; // Append digit to reversed number
            num = num / 10;                    // Drop last digit
        }
        return reversed;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int number = sc.nextInt();

        System.out.println("Reversed number: " + reverse(number));
        sc.close();
    }
}