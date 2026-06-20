import java.util.PriorityQueue;

/**
 * Sequence: 21
 * Company: AMAZON
 * Part: B
 * Topic: HeapPriorityQueue
 * Problem: Kth Largest Element in Array
 */
public class Q021_Kth_Largest_Element_in_Array {
    public static void main(String[] args) {
        int [] nums = { 3,2,1,5,6,4};
        System.out.println(kthLargest(nums, 2));
    }

    static int kthLargest(int[] nums, int k) {
        PriorityQueue<Integer> heap = new PriorityQueue<>();
        for (int x : nums) {
            heap.add(x);
            if (heap.size() > k) {
                heap.poll();
            }
        }
        return heap.peek();
    }
}
