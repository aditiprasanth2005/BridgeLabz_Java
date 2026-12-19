
package javaControlFlow.Level_1;

/*
 * Question 13 - Calculate the sum of the first n natural numbers
 * using a for loop.
 *
 * Input: A positive integer entered by the user.
 * Output: Sum of the first n natural numbers.
 *
 * Hint => Use a for loop to add natural numbers from n down to 1.
 *
 * Author: Aditi Prasanth
 * Date: 19/12/2026
 */

import java.util.Scanner;

public class NaturalNumberSumFor {
    public static void main(String[] args) {

        // Create a Scanner object to accept user input.
        Scanner sc = new Scanner(System.in);

        // Prompt the user to enter a number.
        System.out.print("Input : ");

        // Read the number entered by the user.
        int input = sc.nextInt();

        // Initialise the sum variable to zero.
        int sum = 0;

        // Initialise i with input, repeat while i is positive and decrement i.
        for (int i = input; i > 0; i--) {

            // Add the current value of i to the sum.
            sum += i;
        }

        // Display the calculated sum.
        System.out.print("sum : " + sum);

        // Close the Scanner object.
        sc.close();
    }
}
