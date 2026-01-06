

import java.util.Scanner;

/**
 * Problem: Count the total number of digits in an integer.
 * Time Complexity: O(log10(n)) — we divide the number by 10 in each step.
 * Space Complexity: O(1)
 */
public class CountDigits {

    static int countDigits(int num) {
        // Edge case: 0 has 1 digit
        if (num == 0) {
            return 1;
        }

        // Convert negative numbers to positive before counting
        num = Math.abs(num);

        int count = 0;
        while (num > 0) {
            num = num / 10; // Remove the last digit
            count++;
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int number = sc.nextInt();

        System.out.println("Total digits: " + countDigits(number));
        sc.close();
    }
}