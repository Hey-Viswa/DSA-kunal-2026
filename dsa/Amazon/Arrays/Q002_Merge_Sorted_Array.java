/**
 * Sequence: 2
 * Company: AMAZON
 * Part: A
 * Topic: Arrays
 * Problem: Merge Sorted Array
 */

/*
 * 🧠 THE VISUALIZATION:
 * Example:
 * nums1 = [1, 2, 3, 0, 0, 0], m = 3
 * nums2 = [2, 5, 6], n = 3
 * 
 * Pointers:
 * p1 points to last valid element of nums1: m - 1 = 2 (value: 3)
 * p2 points to last element of nums2: n - 1 = 2 (value: 6)
 * p points to last position of nums1: m + n - 1 = 5
 * 
 * Dry run step-by-step:
 * 1. Compare nums1[2] (3) and nums2[2] (6). 6 > 3 -> Place 6 at nums1[5].
 * nums1 = [1, 2, 3, 0, 0, 6]
 * p2 becomes 1, p becomes 4.
 * 
 * 2. Compare nums1[2] (3) and nums2[1] (5). 5 > 3 -> Place 5 at nums1[4].
 * nums1 = [1, 2, 3, 0, 5, 6]
 * p2 becomes 0, p becomes 3.
 * 
 * 3. Compare nums1[2] (3) and nums2[0] (2). 3 >= 2 -> Place 3 at nums1[3].
 * nums1 = [1, 2, 3, 3, 5, 6]
 * p1 becomes 1, p becomes 2.
 * 
 * 4. Compare nums1[1] (2) and nums2[0] (2). 2 >= 2 -> Place 2 at nums1[2].
 * nums1 = [1, 2, 2, 3, 5, 6]
 * p1 becomes 0, p becomes 1.
 * 
 * 5. Compare nums1[0] (1) and nums2[0] (2). 2 > 1 -> Place 2 at nums1[1].
 * nums1 = [1, 2, 2, 3, 5, 6]
 * p2 becomes -1, p becomes 0.
 * 
 * Loop terminates since p2 < 0.
 */

/*
 * 🔱 THE [THREE-POINTER] PROTOCOL:
 * 1. Initialize pointer p1 at m - 1 (end of active nums1 elements).
 * 2. Initialize pointer p2 at n - 1 (end of nums2 elements).
 * 3. Initialize pointer p at m + n - 1 (end of nums1 array size).
 * 4. Loop while elements remain in nums2 (p2 >= 0):
 * a. If p1 is within bounds (p1 >= 0) and nums1[p1] is greater than nums2[p2],
 * copy nums1[p1] to nums1[p] and decrement p1.
 * b. Otherwise, copy nums2[p2] to nums1[p] and decrement p2.
 * c. Decrement p in each step.
 */
public class Q002_Merge_Sorted_Array {
    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        // TODO: Implement the merge sorted array logic here
        int i = m - 1;
        int j = n - 1;
        int x = m + n - 1;
        while (i >= 0 && j >= 0) {
            if (nums1[i] > nums2[j]) {
                nums1[x] = nums1[i];
                x--;
                i--;
            } else {
                nums1[x] = nums2[j];
                x--;
                j--;
            }
        }
        while (j >= 0) {
            nums1[x] = nums2[j];
            x--;
            j--;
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
