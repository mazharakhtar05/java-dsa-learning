import java.util.Scanner;

public class ArmstrongNumber {
    static int armstrongSum(int number) {
        int temp = number;
        int digits = 0;
        while (temp > 0) {
            digits++;
            temp = temp / 10;
        }
        int sum = 0;
        temp = number;
        while (temp > 0) {
            int lastDigit = temp % 10;
            sum += (int) Math.pow(lastDigit, digits);
            temp = temp / 10;
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int number = sc.nextInt();
        System.out.println("Digit power sum: " + armstrongSum(number));
        sc.close();
    }
}
