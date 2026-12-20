
package javaArray.Level_1;

/*
 * Question 9 - Copy a 2D array into a 1D array.
 * Input: Number of rows, columns and matrix elements.
 * Output: Original matrix and copied 1D array.
 * Hint => Use nested loops to copy each element.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class TwoDToOneDArray {
    public static void main(String[] args) {

        // Create a Scanner object.
        Scanner input = new Scanner(System.in);

        // Get the number of rows and columns.
        System.out.print("Enter number of rows: ");
        int rows = input.nextInt();

        System.out.print("Enter number of columns: ");
        int columns = input.nextInt();

        // Validate dimensions.
        if (rows <= 0 || columns <= 0) {
            System.out.println("Invalid dimensions.");
            input.close();
            return;
        }

        // Create a 2D array.
        int[][] matrix = new int[rows][columns];

        // Get matrix elements from the user.
        System.out.println("Enter matrix elements:");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                matrix[i][j] = input.nextInt();
            }
        }

        // Create a 1D array to store all matrix elements.
        int[] array = new int[rows * columns];

        // Initialize the index for the 1D array.
        int index = 0;

        // Copy elements from the 2D array into the 1D array.
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {

                array[index] = matrix[i][j];
                index++;
            }
        }

        // Display the 1D array.
        System.out.println("Copied 1D array:");

        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i] + " ");
        }

        // Close the Scanner.
        input.close();
    }
}
