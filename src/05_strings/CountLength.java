import java.util.Scanner;

/**
 * Problem: Count the length of a string manually without using length() as the final answer directly.
 * Time Complexity: O(n) | Space Complexity: O(1)
 */
public class CountLength {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string: ");
        String sentence = sc.nextLine();
        int count = 0;

        for (int i = 0; i < sentence.length(); i++) {
            count++;
        }

        System.out.println("Length of the string is: " + count);
        sc.close();
    }
}
