import java.util.*;

/**
 * Source: apna-college-dsa-sheet 1.pdf
 * Sequence: AP010
 * Question: 3Sum
 * Companies: Amazon, Microsoft, Adobe, Samsung, MorganStanley
 */
public class AP010_3Sum {

    /*
     * VISUALIZATION (Two Pointers on Sorted Array)
     *
     * nums (sorted): [-4, -1, -1, 0, 1, 2]
     * i = -1 (index 1), left = 2, right = 5
     * sum = -1 + -1 + 2 = 0 -> record [-1, -1, 2]
     * move left/right and skip duplicates, then continue with next i
     */
    public static List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        if (nums == null || nums.length < 3) {
            return res;
        }

        Arrays.sort(nums);
        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            int left = i + 1;
            int right = nums.length - 1;

            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                if (sum == 0) {
                    res.add(Arrays.asList(nums[i], nums[left], nums[right]));
                    left++;
                    right--;

                    while (left < right && nums[left] == nums[left - 1]) {
                        left++;
                    }
                    while (left < right && nums[right] == nums[right + 1]) {
                        right--;
                    }
                } else if (sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return res;
    }

    public static void solve() {
        int[] nums = {-1, 0, 1, 2, -1, -4};
        System.out.println(threeSum(nums));
    }
}
