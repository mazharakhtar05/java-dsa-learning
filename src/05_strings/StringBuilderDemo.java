/**
 * Topic: String vs StringBuilder Mutability & Performance
 * Demonstrates core StringBuilder methods: append, insert, replace, delete, and reverse.
 */
public class StringBuilderDemo {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Java");

        sb.append(" DSA");
        System.out.println("After append: " + sb);

        sb.insert(5, "Core ");
        System.out.println("After insert: " + sb);

        sb.replace(0, 4, "Modern Java");
        System.out.println("After replace: " + sb);

        sb.delete(12, 17);
        System.out.println("After delete: " + sb);

        sb.reverse();
        System.out.println("After reverse: " + sb);
    }
}
