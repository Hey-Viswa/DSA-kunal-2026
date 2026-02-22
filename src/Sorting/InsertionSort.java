package Sorting;

import java.util.Arrays;

public class InsertionSort {
    public static void sort(int[] arr) {
        if (arr == null || arr.length < 2) {
            return;
        }

        for (int i = 1; i < arr.length; i++) {
            int current = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > current) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = current;
        }
    }

    public static void main(String[] args) {
        int[] arr = {9, 3, 7, 1, 6};
        sort(arr);
        System.out.println("Insertion sort: " + Arrays.toString(arr));
    }
}

