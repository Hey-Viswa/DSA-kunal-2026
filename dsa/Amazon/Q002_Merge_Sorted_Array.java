import java.util.Arrays;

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
 * Pointers (OPTIMAL backward merge):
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
 *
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
 *
 * 📈 COMPLEXITY:
 *  - APPROACH 1 (Brute  : dump nums2 into the tail, then Arrays.sort) : O((m+n) log(m+n)) time
 *  - APPROACH 2 (Optimal: three-pointer backward merge, in place)     : O(m+n) time, O(1) space
 */
public class Q002_Merge_Sorted_Array {

    /* =====================================================================
     * APPROACH 1 — BRUTE FORCE  (dump-the-tail + Arrays.sort)
     * ---------------------------------------------------------------------
     * The lazy-but-correct move: nums1 already has n empty slots at the end
     * (indices m .. m+n-1). Pour all of nums2 into those slots, then let
     * Arrays.sort() untangle the whole thing. Zero pointer-gymnastics, but
     * we pay a sort we did not really need — the inputs were already sorted.
     *
     * Time : O((m + n) log(m + n))   (the sort dominates)
     * Space: O(1) extra in user terms (sort may use O(log n) stack)
     * ===================================================================== */
    public static void mergeBrute(int[] nums1, int m, int[] nums2, int n) {
        // Copy the n elements of nums2 into the empty tail of nums1.
        for (int k = 0; k < n; k++) {
            nums1[m + k] = nums2[k];
        }
        // Let the library sort do the heavy lifting over the full m + n window.
        Arrays.sort(nums1);
    }

    /* =====================================================================
     * APPROACH 2 — OPTIMAL  (three-pointer backward merge, in place)
     * ---------------------------------------------------------------------
     * Walk from the BACK so we always write into already-consumed / empty
     * slots and never clobber an unread value. i scans nums1, j scans nums2,
     * x is the write head at m + n - 1. Drop the larger of the two tails into
     * nums1[x] each step. When nums1 runs out first, flush nums2's leftovers;
     * nums1's own leftovers are already in place.
     *
     * Time : O(m + n)   (each element touched once)
     * Space: O(1)       (pure in-place, no extra array)
     * ===================================================================== */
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
        System.out.println(">> Q002: Merge Sorted Array — Brute vs Optimal\n");

        // Same logical input for BOTH approaches (separate arrays so they don't collide).
        int m = 3, n = 3;

        // --- Approach 1: Brute Force ---
        int[] nums1Brute = { 1, 2, 3, 0, 0, 0 };
        int[] nums2Brute = { 2, 5, 6 };
        System.out.println("[Approach 1: Brute Force — dump + Arrays.sort]");
        System.out.print("Before Merge: ");
        printArray(nums1Brute);
        mergeBrute(nums1Brute, m, nums2Brute, n);
        System.out.print("After  Merge: ");
        printArray(nums1Brute);

        // --- Approach 2: Optimal ---
        int[] nums1Opt = { 1, 2, 3, 0, 0, 0 };
        int[] nums2Opt = { 2, 5, 6 };
        System.out.println("\n[Approach 2: Optimal — three-pointer backward merge]");
        System.out.print("Before Merge: ");
        printArray(nums1Opt);
        merge(nums1Opt, m, nums2Opt, n);
        System.out.print("After  Merge: ");
        printArray(nums1Opt);

        // --- Sanity check: both must agree ---
        System.out.println("\nResults equal? " + Arrays.equals(nums1Brute, nums1Opt));
    }

    private static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}
