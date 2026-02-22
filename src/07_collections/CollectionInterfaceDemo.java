import java.util.ArrayList;
import java.util.Collection;

/**
 * Topic: Java Collection Interface (Root of the Collection Hierarchy)
 * Split from JavaCollectionFramework.collectionFramework()
 */
public class CollectionInterfaceDemo {

    static void collectionFramework() {
        Collection<Integer> nums = new ArrayList<>();

        nums.add(10);
        nums.add(20);
        nums.add(30);
        nums.add(40);
        nums.add(50);

        System.out.println(nums);

        nums.remove(50);
        System.out.println(nums);

        System.out.println(nums.contains(30));
        System.out.println(nums.size());
        System.out.println(nums.isEmpty());
        System.out.println(nums.iterator());

        System.out.println(nums);
    }

    public static void main(String[] args) {
        collectionFramework();
    }
}
