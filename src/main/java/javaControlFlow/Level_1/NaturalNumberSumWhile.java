
package javaControlFlow.Level_1;

/*
 * Question 12 - Calculate the sum of the first n natural numbers
 * using a while loop.
 *
 * Input: A positive integer entered by the user.
 * Output: Sum of the first n natural numbers.
 *
 * Hint => Use a while loop to add natural numbers from n down to 1.
 *
 * Author: Aditi Prasanth
 * Date: 19/12/2026
 */

import java.util.Scanner;

public class NaturalNumberSumWhile {
    public static void main(String[] args) {

        // Create a Scanner object to accept user input.
        Scanner sc = new Scanner(System.in);

        // Prompt the user to enter a number.
        System.out.print("Input : ");

        // Read the number entered by the user.
        int input = sc.nextInt();

        // Initialise the sum variable to zero.
        int sum = 0;

        // Repeat the loop until the input becomes zero.
        while (input >0) {

            // Add the current input value to the sum.
            sum += input;

            // Decrement the input by 1.
            input--;
        }

        // Display the calculated sum.
        System.out.print("sum : " + sum);

        // Close the Scanner object.
        sc.close();
    }
}
