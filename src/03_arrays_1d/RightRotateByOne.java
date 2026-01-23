import java.util.Arrays;

/**
 * Problem: Cyclically right-rotate an array by 1 position.
 * Time Complexity: O(n) | Space Complexity: O(1)
 */
public class RightRotateByOne {

    static int[] shiftBy1(int[] arr) {
        int temp = arr[arr.length - 1];
        for (int i = arr.length - 1; i > 0; i--) {
            arr[i] = arr[i - 1];
        }
        arr[0] = temp;
        return arr;
    }

    public static void main(String[] args) {
        int arr[] = {10, 20, 30, 40, 50, 60, 70};
        System.out.println(Arrays.toString(shiftBy1(arr)));
    }
}
