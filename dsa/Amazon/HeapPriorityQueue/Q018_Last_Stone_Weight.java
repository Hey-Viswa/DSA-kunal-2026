import java.util.PriorityQueue;

/**
 * Sequence: 18
 * Company: AMAZON
 * Part: B
 * Topic: HeapPriorityQueue
 * Problem: Last Stone Weight
 */
public class Q018_Last_Stone_Weight {

    static int lastStoneWeight(int stones[]) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a);
        for (int x : stones) {
            pq.offer(x);
        }
        while (pq.size() > 1) {
            int x = pq.poll();
            int y = pq.poll();
            if (x != y) {
                pq.offer(x - y);
            }
        }
        return pq.isEmpty() ? 0 : pq.poll();
    }

    public static void main(String[] args) {
        // Ready to build the matrix : hehe
    }
}
