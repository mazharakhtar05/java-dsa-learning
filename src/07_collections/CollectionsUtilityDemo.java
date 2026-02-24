import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Topic: java.util.Collections Utility Class — sort, reverse, min, max, frequency, binarySearch
 */
public class CollectionsUtilityDemo {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(40, 10, 30, 20, 10));

        System.out.println("Original: " + list);
        System.out.println("Min: " + Collections.min(list));
        System.out.println("Max: " + Collections.max(list));
        System.out.println("Frequency of 10: " + Collections.frequency(list, 10));

        Collections.sort(list);
        System.out.println("Sorted ascending: " + list);
        System.out.println("Binary search for 30: index " + Collections.binarySearch(list, 30));

        Collections.reverse(list);
        System.out.println("Reversed: " + list);
    }
}
