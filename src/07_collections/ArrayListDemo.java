import java.util.ArrayList;

/**
 * Topic: ArrayList — Dynamic resizable array implementation of List
 * Split from JavaCollectionFramework.ArrayListFramework()
 */
public class ArrayListDemo {

    static void ArrayListFramework() {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);

        System.out.println(list);
        System.out.println(list.get(1));
        list.set(1, 50);
        System.out.println(list);
        list.remove(0);
        System.out.println(list);
    }

    public static void main(String[] args) {
        ArrayListFramework();
    }
}
