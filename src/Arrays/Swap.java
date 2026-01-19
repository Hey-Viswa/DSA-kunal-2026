package Arrays;

public class Swap {
    static void main(String[] args) {
        int [] arr = {1,3,23,18,9};
        swap(arr,1,3);
    }
    static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
