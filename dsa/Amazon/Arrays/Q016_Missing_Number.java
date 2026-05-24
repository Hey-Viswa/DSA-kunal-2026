/**
 * Sequence: 16
 * Company: AMAZON
 * Part: B
 * Topic: Arrays
 * Problem: Missing Number
 */
public class Q016_Missing_Number {
    public static int missingElements(int[] nums) {
        // TODO: implement
        int x_xor = nums.length;
        for (int i = 0; i < nums.length; i++) {
            x_xor = x_xor ^ i;
            x_xor = x_xor ^ nums[i];
        }
        return x_xor;
    }

    public static void main(String[] args) {
        int nums[] = new int[3];
        nums[0] = 3;
        nums[1] = 0;
        nums[2] = 1;
        System.out.println(missingElements(nums));
    }
}
