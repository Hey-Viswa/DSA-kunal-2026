/**
 * Source: apna-college-dsa-sheet 1.pdf
 * Sequence: AP021
 * Question: Count Inversions
 * Companies: Amazon, Microsoft, Adobe, Flipkart, Myntra, BankBazaar
 */
public class AP021_Count_Inversions {

    /*
     * VISUALIZATION (Merge Count)
     *
     * Left:  [1, 5, 6]
     * Right: [2, 3, 4]
     * When 2 is taken before 5 and 6 -> add 2 inversions.
     * Every time right[j] < left[i], add (mid - i + 1).
     */
    public static long countInversions(int[] arr) {
        if (arr == null || arr.length < 2) {
            return 0;
        }
        int[] temp = new int[arr.length];
        return mergeSort(arr, temp, 0, arr.length - 1);
    }

    private static long mergeSort(int[] arr, int[] temp, int left, int right) {
        if (left >= right) {
            return 0;
        }
        int mid = left + (right - left) / 2;
        long count = 0;
        count += mergeSort(arr, temp, left, mid);
        count += mergeSort(arr, temp, mid + 1, right);
        count += merge(arr, temp, left, mid, right);
        return count;
    }

    private static long merge(int[] arr, int[] temp, int left, int mid, int right) {
        int i = left;
        int j = mid + 1;
        int k = left;
        long inversions = 0;

        while (i <= mid && j <= right) {
            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
                inversions += (mid - i + 1);
            }
        }

        while (i <= mid) {
            temp[k++] = arr[i++];
        }
        while (j <= right) {
            temp[k++] = arr[j++];
        }

        for (int idx = left; idx <= right; idx++) {
            arr[idx] = temp[idx];
        }
        return inversions;
    }

    public static void solve() {
        int[] arr = {2, 4, 1, 3, 5};
        System.out.println(countInversions(arr));
    }
}
