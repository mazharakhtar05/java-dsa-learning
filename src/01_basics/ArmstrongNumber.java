import java.util.Scanner;

/**
 * Problem: Check whether a number is an Armstrong (Narcissistic) number.
 * Definition: A number equal to the sum of its own digits each raised to the power of the total number of digits.
 * Example: 153 -> 1^3 + 5^3 + 3^3 = 1 + 125 + 27 = 153 (Armstrong)
 * Time Complexity: O(log10(n))
 * Space Complexity: O(1)
 */
public class ArmstrongNumber {

    static boolean isArmstrong(int number) {
        if (number < 0) {
            return false;
        }

        int originalNumber = number;
        int temp = number;
        int digits = 0;

        // Step 1: Count total number of digits
        while (temp > 0) {
            digits++;
            temp = temp / 10;
        }

        // Step 2: Sum each digit raised to the power of total digits
        int sum = 0;
        temp = number;
        while (temp > 0) {
            int lastDigit = temp % 10;
            sum += (int) Math.pow(lastDigit, digits);
            temp = temp / 10;
        }

        // Step 3: Compare computed sum against original number
        return sum == originalNumber;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int number = sc.nextInt();

        if (isArmstrong(number)) {
            System.out.println(number + " is an Armstrong number.");
        } else {
            System.out.println(number + " is NOT an Armstrong number.");
        }
        sc.close();
    }
}