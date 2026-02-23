import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Topic: LinkedHashSet — Maintains insertion order while preventing duplicates
 * Split from JavaCollectionFramework.LinkedHashSetFramework()
 */
public class LinkedHashSetDemo {

    static void LinkedHashSetFramework() {
        Set<Integer> set = new LinkedHashSet<>();

        set.add(30);
        set.add(10);
        set.add(20);

        System.out.println(set);
    }

    public static void main(String[] args) {
        LinkedHashSetFramework();
    }
}
