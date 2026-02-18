import java.util.Scanner;

/**
 * Problem: Toggle the case of every alphabetic character (uppercase -> lowercase, lowercase -> uppercase).
 * Time Complexity: O(n) | Space Complexity: O(n)
 */
public class ToggleCaseString {

    static String toggleCase(String str) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                result.append((char) (ch - 32));
            } else if (ch >= 'A' && ch <= 'Z') {
                result.append((char) (ch + 32));
            } else {
                result.append(ch);
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter string: ");
        String str = sc.nextLine();

        System.out.println("Toggled: " + toggleCase(str));
        sc.close();
    }
}
