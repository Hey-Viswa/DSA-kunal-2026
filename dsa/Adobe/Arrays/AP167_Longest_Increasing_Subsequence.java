import java.util.Arrays;

/**
 * Source: apna-college-dsa-sheet 1.pdf
 * Sequence: AP167
 * Question: Longest Increasing Subsequence
 * Companies: Google, Meta, Adobe, GoldmanSachs, TCS, Accenture, Citrix, Rubrik
 */
public class AP167_Longest_Increasing_Subsequence {

    /*
     * VISUALIZATION (Patience Tails)
     *
     * nums: [10,9,2,5,3,7,101,18]
     * tails after each step:
     * [10] -> [9] -> [2] -> [2,5] -> [2,3] -> [2,3,7] -> [2,3,7,101] -> [2,3,7,18]
     */
    public static int lengthOfLIS(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        int[] tails = new int[nums.length];
        int size = 0;
        for (int num : nums) {
            int i = Arrays.binarySearch(tails, 0, size, num);
            if (i < 0) {
                i = -i - 1;
            }
            tails[i] = num;
            if (i == size) {
                size++;
            }
        }
        return size;
    }

    public static void solve() {
        int[] nums = {10, 9, 2, 5, 3, 7, 101, 18};
        System.out.println(lengthOfLIS(nums));
    }
}
