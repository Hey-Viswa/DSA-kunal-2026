/**
 * Sequence: 6
 * Company: AMAZON
 * Part: A
 * Topic: Arrays
 * Problem: Sum of Subarray Ranges
 */
public class Q006_Sum_of_Subarray_Ranges {
    public static long subArrayRange(int[] nums) {
        // TODO: implement
        int n = nums.length;
        long ans = 0;
        for (int i = 0; i < n; i++) {
            int min_value = nums[i];
            int max_value = nums[i];
            for (int j = 0; j < n; j++) {
                max_value = Math.max(max_value, nums[j]);
                min_value = Math.min(min_value, nums[j]);
                ans += max_value - min_value;

            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int [] nums = {1,2,3};
        System.out.println(subArrayRange(nums));
    }
}
