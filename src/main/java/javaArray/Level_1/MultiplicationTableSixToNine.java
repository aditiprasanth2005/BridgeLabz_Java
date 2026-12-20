
package javaArray.Level_1;

/*
 * Question 5 - Print multiplication table from 6 to 9.
 * Input: An integer number.
 * Output: Multiplication results from 6 to 9.
 * Hint => Store the results in an array.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class MultiplicationTableSixToNine {
    public static void main(String[] args) {

        // Create a Scanner object.
        Scanner input = new Scanner(System.in);

        // Get the number from the user.
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Create an array to store four multiplication results.
        int[] multiplicationResult = new int[4];

        // Calculate multiplication results from 6 to 9.
        for (int i = 0; i < multiplicationResult.length; i++) {
            multiplicationResult[i] = number * (i + 6);
        }

        // Display the multiplication results.
        for (int i = 0; i < multiplicationResult.length; i++) {
            System.out.println(number + " * " + (i + 6) + " = "
                    + multiplicationResult[i]);
        }

        // Close the Scanner.
        input.close();
    }
}
