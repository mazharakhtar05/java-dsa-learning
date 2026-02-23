import java.util.HashSet;
import java.util.Set;

/**
 * Topic: Set Interface & HashSet — Unordered unique elements backed by a hash table
 * Merged from JavaCollectionFramework.SetFramework() and HashFramework()
 */
public class HashSetDemo {

    static void SetFramework() {
        Set<Integer> numbers = new HashSet<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(10);
        numbers.add(30);

        System.out.println(numbers);
    }

    static void HashFramework() {
        HashSet<String> cities = new HashSet<>();

        cities.add("Delhi");
        cities.add("Mumbai");
        cities.add("Delhi");

        System.out.println(cities);
        System.out.println(cities.size());
    }

    public static void main(String[] args) {
        SetFramework();
        HashFramework();
    }
}
