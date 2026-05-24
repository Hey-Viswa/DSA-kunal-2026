import java.util.Arrays;

/**
 * Source: apna-college-dsa-sheet 1.pdf
 * Sequence: AP013
 * Question: Next permutation
 * Companies: Adobe, Uber, GoldmanSachs
 */
public class AP013_Next_permutation {

    /*
     * VISUALIZATION (Pivot + Swap + Reverse)
     *
     * nums: [1, 3, 5, 4, 2]
     * pivot = index 1 (3) because 3 < 5
     * swap with rightmost bigger (4) -> [1, 4, 5, 3, 2]
     * reverse suffix -> [1, 4, 2, 3, 5]
     */
    public static void nextPermutation(int[] nums) {
        if (nums == null || nums.length <= 1) {
            return;
        }

        int i = nums.length - 2;
        while (i >= 0 && nums[i] >= nums[i + 1]) {
            i--;
        }

        if (i >= 0) {
            int j = nums.length - 1;
            while (j > i && nums[j] <= nums[i]) {
                j--;
            }
            swap(nums, i, j);
        }

        reverse(nums, i + 1, nums.length - 1);
    }

    private static void reverse(int[] nums, int left, int right) {
        while (left < right) {
            swap(nums, left++, right--);
        }
    }

    private static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    public static void solve() {
        int[] nums = {1, 3, 5, 4, 2};
        nextPermutation(nums);
        System.out.println(Arrays.toString(nums));
    }
}
