import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

/**
 * Topic: Stack (LIFO), Queue (FIFO), and ArrayDeque (Double-Ended Queue)
 * Essential DSA collections for recursion simulation, BFS, and sliding window problems.
 */
public class StackAndQueueDemo {

    static void stackDemo() {
        Stack<Integer> stack = new Stack<>();
        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Stack: " + stack);
        System.out.println("Top (peek): " + stack.peek());
        System.out.println("Popped: " + stack.pop());
        System.out.println("After pop: " + stack);
    }

    static void queueAndDequeDemo() {
        Queue<String> queue = new LinkedList<>();
        queue.offer("First");
        queue.offer("Second");
        queue.offer("Third");

        System.out.println("
Queue: " + queue);
        System.out.println("Front (peek): " + queue.peek());
        System.out.println("Removed (poll): " + queue.poll());
        System.out.println("After poll: " + queue);

        Deque<Integer> deque = new ArrayDeque<>();
        deque.offerFirst(1);
        deque.offerLast(2);
        deque.offerFirst(0);
        System.out.println("
ArrayDeque: " + deque);
    }

    public static void main(String[] args) {
        stackDemo();
        queueAndDequeDemo();
    }
}
