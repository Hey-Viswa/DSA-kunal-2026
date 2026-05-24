import java.util.*;

/**
 * Source: apna-college-dsa-sheet 1.pdf
 * Sequence: AP123
 * Question: K most Frequent Elements
 * Companies: Amazon, Google, Meta, Adobe, Oracle, Apple, TCS, Infosys, Hive
 */
public class AP123_K_most_Frequent_Elements {

    /*
     * VISUALIZATION (Min-Heap of Size k)
     *
     * nums: [1,1,1,2,2,3], k = 2
     * freq: 1->3, 2->2, 3->1
     * heap keeps top k by popping smallest freq
     */
    public static int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        PriorityQueue<int[]> minHeap = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            minHeap.offer(new int[]{entry.getKey(), entry.getValue()});
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }

        int[] res = new int[minHeap.size()];
        for (int i = res.length - 1; i >= 0; i--) {
            res[i] = minHeap.poll()[0];
        }
        return res;
    }

    public static void solve() {
        int[] nums = {1, 1, 1, 2, 2, 3};
        System.out.println(Arrays.toString(topKFrequent(nums, 2)));
    }
}
