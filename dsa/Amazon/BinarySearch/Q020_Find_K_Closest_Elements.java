import java.util.*;

/**
 * Sequence: 20
 * Company: AMAZON
 * Part: B
 * Topic: BinarySearch
 * Problem: Find K Closest Elements
 */
public class Q020_Find_K_Closest_Elements {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5 };
        System.out.println(find_K_Closest_Elements(arr, 4, 3));
    }

    public static List<Integer> find_K_Closest_Elements(int[] arr, int k, int x) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        for (int integer : arr) {
            if (k > 0) {
                minHeap.offer(integer);
                k--;
            } else if (Math.abs(minHeap.peek() - x) > Math.abs(integer - x)) {
                minHeap.poll();
                minHeap.offer(integer);
            }
        }
        List<Integer> ans = new ArrayList<>();
        while (!minHeap.isEmpty()) {
            ans.add(minHeap.poll());
        }
        return ans;
    }
}
