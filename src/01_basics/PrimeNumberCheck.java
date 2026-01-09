

import java.util.Scanner;

/**
 * Problem: Check if a given integer is a Prime number.
 * Optimization: Divisors occur in pairs (a * b = n). If n has a factor > sqrt(n),
 * the corresponding paired factor must be < sqrt(n). Hence, checking up to sqrt(n) suffices.
 * Time Complexity: O(sqrt(n))
 * Space Complexity: O(1)
 */
public class PrimeNumberCheck {

    static boolean isPrime(int n) {
        // Numbers <= 1 are not prime
        if (n <= 1) {
            return false;
        }

        // Check divisibility from 2 up to sqrt(n)
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return false; // Found a divisor, so not prime
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int number = sc.nextInt();

        if (isPrime(number)) {
            System.out.println(number + " is a Prime number.");
        } else {
            System.out.println(number + " is NOT a Prime number.");
        }
        sc.close();
    }
}