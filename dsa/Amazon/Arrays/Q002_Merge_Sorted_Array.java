/**
 * Sequence: 2
 * Company: AMAZON
 * Part: A
 * Topic: Arrays
 * Problem: Merge Sorted Array
 * 
 * 🧠 THE VISUALIZATION:
 * nums1 = [1, 2, 3, 0, 0, 0], m = 3
 * nums2 = [2, 5, 6], n = 3
 * 
 * Pointers:
 * - i: read pointer for nums1 (starts at m - 1 = 2)
 * - j: read pointer for nums2 (starts at n - 1 = 2)
 * - x: write pointer for nums1 (starts at m + n - 1 = 5)
 * 
 * ASCII Tracing Table:
 * ┌──────┬───────┬───────┬───────┬─────────────────────────┬───────────────────────┐
 * │ Step │   i   │   j   │   x   │      Comparison         │     nums1 Result      │
 * ├──────┼───────┼───────┼───────┼─────────────────────────┼───────────────────────┤
 * │  Init│   2   │   2   │   5   │            -            │ [1, 2, 3, 0, 0, 0]    │
 * │  1   │   2   │   2   │   5   │ nums1[2](3) < nums2[2](6)│ [1, 2, 3, 0, 0, 6]    │
 * │  2   │   2   │   1   │   4   │ nums1[2](3) < nums2[1](5)│ [1, 2, 3, 0, 5, 6]    │
 * │  3   │   2   │   0   │   3   │ nums1[2](3) > nums2[0](2)│ [1, 2, 3, 3, 5, 6]    │
 * │  4   │   1   │   0   │   2   │ nums1[1](2) = nums2[0](2)│ [1, 2, 2, 3, 5, 6]    │
 * │  5   │   0   │   0   │   1   │ nums1[0](1) < nums2[0](2)│ [1, 2, 2, 3, 5, 6]    │
 * └──────┴───────┴───────┴───────┴─────────────────────────┴───────────────────────┘
 * End: j becomes -1. Loop terminates. Final array: [1, 2, 2, 3, 5, 6]
 */

/*
 * 🔱 THE [THREE-POINTER BACKWARD-MERGE] PROTOCOL:
 * 1. Initialize pointer `i` at `m - 1` (end of initialized elements in `nums1`).
 * 2. Initialize pointer `j` at `n - 1` (end of elements in `nums2`).
 * 3. Initialize pointer `x` at `m + n - 1` (end of total capacity of `nums1`).
 * 4. Iterate while both arrays have elements left to compare (`i >= 0 && j >= 0`):
 *    - Compare `nums1[i]` with `nums2[j]`.
 *    - Assign the larger element to `nums1[x]`.
 *    - Decrement `x` and the read pointer of the array whose element was copied.
 * 5. Handle leftovers: If elements remain in `nums2` (`j >= 0`), copy them directly
 *    to `nums1` (indices `0` to `x`).
 *    (Remaining elements of `nums1` are already in their correct places, so we do not
 *    need a leftover loop for `i`).
 */
public class Q002_Merge_Sorted_Array {
    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1;
        int j = n - 1;
        int x = m + n - 1;

        // Merge from the back to utilize the buffer space without overwriting elements
        while (i >= 0 && j >= 0) {
            if (nums1[i] > nums2[j]) {
                nums1[x] = nums1[i];
                i--;
            } else {
                nums1[x] = nums2[j];
                j--;
            }
            x--;
        }

        // Copy remaining elements from nums2 if nums1 finishes first
        while (j >= 0) {
            nums1[x] = nums2[j];
            j--;
            x--;
        }
    }

    public static void main(String[] args) {
        int[] nums1 = { 1, 2, 3, 0, 0, 0 };
        int m = 3;
        int[] nums2 = { 2, 5, 6 };
        int n = 3;

        System.out.println("Before Merge:");
        printArray(nums1);

        merge(nums1, m, nums2, n);

        System.out.println("After Merge:");
        printArray(nums1);
    }

    private static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}
