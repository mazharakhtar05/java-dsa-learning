import java.util.LinkedList;

/**
 * Topic: LinkedList — Doubly-linked list implementation supporting addFirst & addLast
 * Split from JavaCollectionFramework.LinkedListFramework()
 */
public class LinkedListDemo {

    static void LinkedListFramework() {
        LinkedList<Integer> list = new LinkedList<>();
        list.add(10);
        list.add(20);
        list.add(30);

        list.addFirst(5);
        list.addLast(40);

        System.out.println(list);
    }

    public static void main(String[] args) {
        LinkedListFramework();
    }
}
