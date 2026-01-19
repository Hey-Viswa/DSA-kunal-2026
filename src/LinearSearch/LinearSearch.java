package LinearSearch;

public class LinearSearch {
    static void main(String[] args) {
        int[] nums = {23, 45, 1, 2, 8, 19};
        int target = 19;
        int index = linearSearch(nums, target);
        System.out.println("Index of " + target + " is " + index);
    }

    // Edge Case Optimizations:
    // 1. Null check: Handles null array input to prevent NullPointerException
    // 2. Empty array check: Returns -1 for arrays with length 0
    // 3. Enhanced for-loop: Removed unnecessary variable assignment for cleaner code
    // 4. Direct comparison: Compares arr[i] directly with target, avoiding extra memory allocation
    static int linearSearch(int[] arr, int target) {
        // Edge Case 1: Null array check
        if (arr == null) {
            return -1;
        }

        // Edge Case 2: Empty array check
        if (arr.length == 0) {
            return -1;
        }

        // Optimized loop: Direct comparison without intermediate variable
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }

        // Edge Case 3: Element not found
        return -1;
    }
}