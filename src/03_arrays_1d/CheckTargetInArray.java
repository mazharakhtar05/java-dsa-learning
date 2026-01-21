/**
 * Problem: Check whether a given target integer exists in the array.
 * Time Complexity: O(n) | Space Complexity: O(1)
 */
public class CheckTargetInArray {

    static boolean findTarget(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 7, 5};
        boolean ans = findTarget(arr, 11);
        System.out.println(ans);
    }
}
