import java.util.Scanner;

/**
 * Problem: Build Array from Permutation (LeetCode 1920)
 * Given a zero-based permutation array, build ans where ans[i] = nums[nums[i]].
 * Time Complexity: O(n) | Space Complexity: O(n)
 */
public class BuildArrayFromPermutation {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Size of array: ");
        int n = sc.nextInt();

        int[] array = new int[n];
        int[] newArray = new int[n];

        System.out.println("Enter the elements:");
        for (int i = 0; i < n; i++) {
            array[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            newArray[i] = array[array[i]];
        }

        for (int i = 0; i < newArray.length; i++) {
            System.out.print(newArray[i] + " ");
        }

        sc.close();
    }
}
