import java.util.Set;
import java.util.TreeSet;

/**
 * Topic: TreeSet & NavigableSet Operations — Sorted unique elements with lower, higher, floor, and ceiling
 * Merged from JavaCollectionFramework.TreeSetFramework() and TreeSetOperation()
 */
public class TreeSetDemo {

    static void TreeSetFramework() {
        Set<Integer> numbers = new TreeSet<>();

        numbers.add(50);
        numbers.add(10);
        numbers.add(30);
        numbers.add(20);

        System.out.println(numbers);
    }

    static void TreeSetOperation() {
        TreeSet<Integer> set = new TreeSet<>();
        set.add(10);
        set.add(20);
        set.add(30);
        set.add(40);
        set.add(50);

        /*
         * lower(x)   -> largest value < x
         * higher(x)  -> smallest value > x
         * floor(x)   -> largest value <= x
         * ceiling(x) -> smallest value >= x
         */
        System.out.println(set.lower(30));
        System.out.println(set.higher(30));
        System.out.println(set.floor(35));
        System.out.println(set.ceiling(35));
    }

    public static void main(String[] args) {
        TreeSetFramework();
        System.out.println("--- Navigable Operations ---");
        TreeSetOperation();
    }
}
