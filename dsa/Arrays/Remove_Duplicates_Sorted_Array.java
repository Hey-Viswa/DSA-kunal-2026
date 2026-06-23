/**
 * Sequence: 1
 * Company: AMAZON
 * Part: A
 * Topic: Arrays
 * Problem: Remove Duplicates (Sorted Array)
 */
public class Q001_Remove_Duplicates_Sorted_Array {
    public static int removeDuplicates(int[] nums) {
        int i = 0;
        int j = 1;
        for (j = 0; j < nums.length; j++) {
            if (nums[i] < nums[j]) {
                int temp = nums[i + 1];
                nums[i + 1] = nums[j];
                nums[j] = temp;
                i++;
            }
        }
        return i + 1;
    }

    public static void main(String[] args) {
        int[] nums = { 0, 1, 1, 1, 2, 2, 3 };
        int k = removeDuplicates(nums);
        System.out.println("Unique count: " + k);
        for (int i = 0; i < k; i++) {
            System.out.print(nums[i] + " ");
        }
        System.out.println();
    }
}
