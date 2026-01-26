import java.util.Arrays;

/**
 * Problem: Find the union (distinct elements) of two arrays.
 * Fix Note: Trimmed trailing unused 0s using Arrays.copyOf(unionArray, index).
 * Time Complexity: O((n + m)^2) | Space Complexity: O(n + m)
 */
public class UnionOfTwoArrays {

    static int[] unionOfArrayElement(int[] array1, int[] array2) {
        int[] newArray = new int[array1.length + array2.length];
        int[] unionArray = new int[newArray.length];

        for (int i = 0; i < array1.length; i++) {
            newArray[i] = array1[i];
        }
        for (int i = 0; i < array2.length; i++) {
            newArray[array1.length + i] = array2[i];
        }

        int index = 0;

        for (int i = 0; i < newArray.length; i++) {
            boolean found = false;
            for (int j = 0; j < index; j++) {
                if (unionArray[j] == newArray[i]) {
                    found = true;
                    break;
                }
            }
            if (!found) {
                unionArray[index] = newArray[i];
                index++;
            }
        }

        return Arrays.copyOf(unionArray, index);
    }

    public static void main(String[] args) {
        int array1[] = {1, 2, 3, 3, 4, 5};
        int array2[] = {6, 7, 8, 9, 9, 0};
        System.out.println(Arrays.toString(unionOfArrayElement(array1, array2)));
    }
}
