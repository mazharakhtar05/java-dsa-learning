/**
 * Problem: Find the first element that breaks strictly ascending order (returns -1 if sorted).
 * Time Complexity: O(n) | Space Complexity: O(1)
 */
public class FirstUnsortedElement {

    static int unsortedElement(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            if (!(arr[i + 1] > arr[i])) {
                return arr[i + 1];
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 5, 3, 6};
        System.out.println(unsortedElement(arr));
    }
}
