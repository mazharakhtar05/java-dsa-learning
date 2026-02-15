import java.util.Scanner;

/**
 * Problem: Traverse a string and print each character on a new line.
 * Time Complexity: O(n) | Space Complexity: O(1)
 */
public class PrintCharacter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Word: ");
        String sentence = sc.nextLine();

        for (int i = 0; i < sentence.length(); i++) {
            System.out.println(sentence.charAt(i));
        }
        sc.close();
    }
}
