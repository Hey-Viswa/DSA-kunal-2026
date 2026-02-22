package Sorting;

public class FirstMissingPositive {
    static void main(String[] args) {

    }
    public int firstMissingPositive(int[] nums) {
        int i = 0;
        while (i < nums.length) {
            int correct = nums[i] - 1;   // FIXED
            if (nums[i]> 0 && nums[i] != nums[correct]&& nums[i] <= nums.length) {
                swap(nums, i, correct);
            } else {
                i++;
            }
        }

        for (int index = 0; index < nums.length; index++) {
            if (nums[index] != index) {   // FIXED
             return  index + 1;
            }
        }
        // case 2
        return nums.length + 1;
    }

    static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
