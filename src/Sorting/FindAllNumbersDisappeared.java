package Sorting;

import java.util.ArrayList;
import java.util.List;

// On LeetCode, you just copy the code inside this class.
// The class name there must be "Solution".
// The method signature must match exactly what LeetCode provides in the template.
public class FindAllNumbersDisappeared {

    // This method name and signature must match the LeetCode problem description.
    // LeetCode Problem 448: Find All Numbers Disappeared in an Array
    public List<Integer> findDisappearedNumbers(int[] nums) {
        List<Integer> ans = new ArrayList<>();

        // Cyclic Sort: Place each number at its correct index (i.e. nums[i] should be at index nums[i] - 1)
        int i = 0;
        while (i < nums.length) {
            int correctIndex = nums[i] - 1;
            // Check if the number is within range [1, N] and not already at its correct position
            if (nums[i] >= 1 && nums[i] <= nums.length && nums[i] != nums[correctIndex]) {
                swap(nums, i, correctIndex);
            } else {
                i++;
            }
        }

        // Find missing numbers
        for (int index = 0; index < nums.length; index++) {
            if (nums[index] != index + 1) {
                ans.add(index + 1);
            }
        }
        return ans;
    }

    private void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // Driver code for local testing
    public static void main(String[] args) {
        FindAllNumbersDisappeared solution = new FindAllNumbersDisappeared();
        int[] nums = {4, 3, 2, 7, 8, 2, 3, 1};
        System.out.println(solution.findDisappearedNumbers(nums));
    }
}

