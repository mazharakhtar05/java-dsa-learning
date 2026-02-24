import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

/**
 * Topic: Map Interface — HashMap (unordered O(1)), LinkedHashMap (insertion-ordered), and TreeMap (sorted keys O(log n))
 */
public class HashMapAndTreeMapDemo {
    public static void main(String[] args) {
        // 1. HashMap: Fast O(1) lookup, no guaranteed key order
        Map<String, Integer> scores = new HashMap<>();
        scores.put("Mazhar", 95);
        scores.put("Lakshya", 88);
        scores.put("Uzair", 91);
        scores.put("Mazhar", 98); // Overwrites existing value

        System.out.println("HashMap: " + scores);
        System.out.println("Get Mazhar: " + scores.get("Mazhar"));
        System.out.println("GetOrDefault (Aqif): " + scores.getOrDefault("Aqif", 0));

        // 2. LinkedHashMap: Preserves insertion order
        Map<String, Integer> orderedScores = new LinkedHashMap<>(scores);
        System.out.println("
LinkedHashMap: " + orderedScores);

        // 3. TreeMap: Keys sorted in natural ascending order
        Map<String, Integer> sortedScores = new TreeMap<>(scores);
        System.out.println("TreeMap (sorted by key): " + sortedScores);
    }
}
