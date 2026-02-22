package Sorting;

import java.util.Arrays;

public class SortingRunner {
    private static int[] copy(int[] arr) {
        return Arrays.copyOf(arr, arr.length);
    }

    public static void main(String[] args) {
        int[] base = {5, 1, 4, 2, 8};

        int[] bubble = copy(base);
        BubbleSort.sort(bubble);
        System.out.println("Bubble sort:   " + Arrays.toString(bubble));

        int[] insertion = copy(base);
        InsertionSort.sort(insertion);
        System.out.println("Insertion sort:" + Arrays.toString(insertion));

        int[] selection = copy(base);
        SelectionSort.sort(selection);
        System.out.println("Selection sort:" + Arrays.toString(selection));

        int[] cyclic = {3, 5, 2, 1, 4};
        CyclicSort.sort(cyclic);
        System.out.println("Cyclic sort:   " + Arrays.toString(cyclic));
    }
}

