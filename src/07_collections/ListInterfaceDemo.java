import java.util.ArrayList;
import java.util.List;

/**
 * Topic: List Interface — Indexed operations (add at index, get, set, remove, clear)
 * Split from JavaCollectionFramework.listFramework()
 */
public class ListInterfaceDemo {

    static void listFramework() {
        List<String> names = new ArrayList<>();
        names.add("Mazhar");
        names.add(1, "Lakshya");
        names.add("Uzair");

        System.out.println(names);
        System.out.println(names.get(1));

        System.out.println(names.set(2, "Aqif and  Mazhar Akhtar "));
        System.out.println(names);

        names.remove("Aqif");
        names.add("Uzair");
        System.out.println(names);

        names.clear();
        System.out.println(names);
    }

    public static void main(String[] args) {
        listFramework();
    }
}
