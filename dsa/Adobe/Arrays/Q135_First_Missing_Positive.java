import java.util.Arrays;

/**
 * Sequence: 135
 * Company: ADOBE
 * Part: B
 * Topic: Arrays
 * Problem: First Missing Positive
 */
public class Q135_First_Missing_Positive {

    /*
     * VISUALIZATION (Place Each Value at Its Index)
     *
     * nums: [3,4,-1,1]
     * place 1 at idx 0, 3 at idx 2, 4 at idx 3 -> [1,-1,3,4]
     * first mismatch index 1 -> answer 2
     */
    public static int firstMissingPositive(int[] nums) {
        int n = nums.length;
        for (int i = 0; i < n; i++) {
            while (nums[i] >= 1 && nums[i] <= n && nums[nums[i] - 1] != nums[i]) {
                swap(nums, i, nums[i] - 1);
            }
        }

        for (int i = 0; i < n; i++) {
            if (nums[i] != i + 1) {
                return i + 1;
            }
        }
        return n + 1;
    }

    private static void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    public static void solve() {
        int[] nums = {3, 4, -1, 1};
        System.out.println(firstMissingPositive(nums) + " -> " + Arrays.toString(nums));
    }
}
