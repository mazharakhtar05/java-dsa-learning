
import java.util.Scanner;

/**
 * Problem: Print the first N terms of the Fibonacci sequence (0, 1, 1, 2, 3, 5, 8...).
 * Approach: Iterative two-variable state tracking.
 * Time Complexity: O(n)
 * Space Complexity: O(1)
 */
public class FibonacciSeries {

    static void printFibonacci(int n) {
        if (n <= 0) {
            System.out.println("Please enter a positive count.");
            return;
        }

        int first = 0, second = 1;
        System.out.print("Fibonacci Series (" + n + " terms): ");

        for (int i = 1; i <= n; i++) {
            System.out.print(first + (i < n ? ", " : "\n"));
            int next = first + second;
            first = second;
            second = next;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of terms (N): ");
        int n = sc.nextInt();

        printFibonacci(n);
        sc.close();
    }
}