package BinarySearch;

public class BinarySearchAlgorithm {
    static void main(String[] args) {
        int [] arr = {1, 2, 3, 4, 5};
        int target = 3;
        System.out.println(binarySearch(arr, target));
    }

    // return the index
    static int binarySearch(int[] arr, int target) {
        int start = 0;
        int end = arr.length - 1;
        while (start <= end) {
            int mid = start + (end - start) / 2; // might be possible that the range exceeds the range of numbers
            if (target == arr[mid]) {
                end = mid - 1;
            } else if (target > arr[mid]) {
                start = mid + 1;
            } else {
                return mid;
            }
        }
        return -1;
    }
}
