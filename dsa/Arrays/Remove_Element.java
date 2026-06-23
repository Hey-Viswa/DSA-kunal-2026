import java.util.Arrays;

/**
 * Sequence: 125
 * Company: ADOBE
 * Part: B
 * Topic: Arrays
 * Problem: Remove Element
 */
public class Q125_Remove_Element {

    /*
     * VISUALIZATION (Slow/Fast Rewrite)
     *
     * nums = [3,2,2,3], val = 3
     * fast scans -> keep 2,2 -> nums becomes [2,2,_,_], len = 2
     */
    public static int removeElement(int[] nums, int val) {
        int slow = 0;
        for (int fast = 0; fast < nums.length; fast++) {
            if (nums[fast] != val) {
                nums[slow++] = nums[fast];
            }
        }
        return slow;
    }

    public static void solve() {
        int[] nums = {3, 2, 2, 3};
        int len = removeElement(nums, 3);
        System.out.println(len + " -> " + Arrays.toString(Arrays.copyOf(nums, len)));
    }
}
