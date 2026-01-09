

import java.util.Scanner;

/**
 * Problem: Find the Greatest Common Divisor (GCD / HCF) and Least Common Multiple (LCM) of two numbers.
 * Approach: Euclidean Algorithm -> gcd(a, b) = gcd(b, a % b) until b == 0.
 * Formula: LCM(a, b) = (a * b) / GCD(a, b)
 * Time Complexity: O(log(min(a, b)))
 * Space Complexity: O(1)
 */
public class GcdAndLcm {

    static int findGcd(int a, int b) {
        a = Math.abs(a);
        b = Math.abs(b);

        while (b != 0) {
            int remainder = a % b;
            a = b;
            b = remainder;
        }
        return a;
    }

    static int findLcm(int a, int b) {
        if (a == 0 || b == 0) {
            return 0;
        }
        // Divide before multiplying to avoid integer overflow
        return Math.abs(a / findGcd(a, b) * b);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();
        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        System.out.println("GCD: " + findGcd(num1, num2));
        System.out.println("LCM: " + findLcm(num1, num2));
        sc.close();
    }
}