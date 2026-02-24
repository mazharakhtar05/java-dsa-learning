import java.util.Collections;
import java.util.PriorityQueue;

/**
 * Topic: PriorityQueue — Min-Heap (default) and Max-Heap (Collections.reverseOrder())
 * Essential for Top-K elements, Dijkstra's algorithm, and scheduling problems.
 */
public class PriorityQueueHeapDemo {
    public static void main(String[] args) {
        // Default: Min-Heap (smallest element at head)
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        minHeap.offer(40);
        minHeap.offer(10);
        minHeap.offer(30);
        minHeap.offer(20);

        System.out.println("Min-Heap peek: " + minHeap.peek());
        System.out.print("Min-Heap poll order: ");
        while (!minHeap.isEmpty()) {
            System.out.print(minHeap.poll() + " ");
        }
        System.out.println();

        // Max-Heap (largest element at head)
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        maxHeap.offer(40);
        maxHeap.offer(10);
        maxHeap.offer(30);
        maxHeap.offer(20);

        System.out.println("
Max-Heap peek: " + maxHeap.peek());
        System.out.print("Max-Heap poll order: ");
        while (!maxHeap.isEmpty()) {
            System.out.print(maxHeap.poll() + " ");
        }
        System.out.println();
    }
}
