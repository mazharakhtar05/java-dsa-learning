import java.util.Arrays;

/**
 * Problem: Cyclically right-rotate an array by K positions.
 * Time Complexity: O(n * k) | Space Complexity: O(1)
 */
public class RightRotateByK {

    static int[] shiftByKPosition(int[] arr, int k) {
        int start = 0;

        for (int i = 0; i < k; i++) {
            int temp = arr[arr.length - 1];

            for (int j = arr.length - 1; j > start; j--) {
                arr[j] = arr[j - 1];
            }
            arr[start] = temp;
        }

        return arr;
    }

    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 5, 6};
        int k = 2;
        System.out.println(Arrays.toString(shiftByKPosition(arr, k)));
    }
}
