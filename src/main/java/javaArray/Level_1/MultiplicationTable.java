
package javaArray.Level_1;

/*
 * Question 3 - Print multiplication table using an array.
 * Input: An integer number.
 * Output: Multiplication table from 1 to 10.
 * Hint => Store multiplication results in an array.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {

        // Create a Scanner object.
        Scanner input = new Scanner(System.in);

        // Get the number from the user.
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Create an array to store multiplication results.
        int[] multiplicationResult = new int[10];

        // Calculate and store the multiplication results.
        for (int i = 0; i < multiplicationResult.length; i++) {
            multiplicationResult[i] = number * (i + 1);
        }

        // Display the multiplication table.
        for (int i = 0; i < multiplicationResult.length; i++) {
            System.out.println(number + " * " + (i + 1) + " = "
                    + multiplicationResult[i]);
        }

        // Close the Scanner.
        input.close();
    }
}
