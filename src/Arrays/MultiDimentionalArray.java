package Arrays;

import java.util.Scanner;

public class MultiDimentionalArray {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        int[][] arr = new int[3][4];

        System.out.println("Please enter " + (arr.length * arr[0].length) + " integers:");

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                // Check if the input is an integer to prevent InputMismatchException
                while (!in.hasNextInt()) {
                    System.out.println("That's not an integer! Please try again.");
                    in.next(); // Consume the invalid input
                }
                arr[i][j] = in.nextInt();
            }
        }

        System.out.println("The 2D Array is:");
        for (int[] ints : arr) {
            for (int anInt : ints) {
                System.out.print(anInt + " ");
            }
            System.out.println(); // New line after each row
        }
        
        in.close();
    }
}
