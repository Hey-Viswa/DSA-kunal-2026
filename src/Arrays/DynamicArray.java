package Arrays;

import java.util.ArrayList;

public class DynamicArray {
    public static void main(String[] args) {
        ArrayList<Integer> arr = new ArrayList<>();

        // Adding elements to the ArrayList
        arr.add(10);
        arr.add(20);
        arr.add(30);
        arr.add(40);
        arr.add(50);

        // Display the ArrayList
        System.out.println("ArrayList: " + arr);

        // Accessing elements by index
        System.out.println("Element at index 2: " + arr.get(2));

        // Removing an element
        arr.remove(1); // Removes element at index 1
        System.out.println("After removing element at index 1: " + arr);

        // Display size of ArrayList
        System.out.println("Size of ArrayList: " + arr.size());
    }
}
