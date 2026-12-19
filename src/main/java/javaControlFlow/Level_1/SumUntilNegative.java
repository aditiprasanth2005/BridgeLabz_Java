
package javaControlFlow.Level_1;

/*
 * Question 11 - Calculate the sum of numbers until a negative
 * number is entered by the user.
 *
 * Input: A sequence of integers entered by the user.
 * Output: Sum of non-negative numbers entered before a negative number.
 *
 * Hint => Use a while loop with break to terminate when
 * a negative number is entered.
 *
 * Author: Aditi Prasanth
 * Date: 19/12/2026
 */

import java.util.Scanner;

public class SumUntilNegative {
    public static void main(String[] args) {

        // Create a Scanner object to accept user input.
        Scanner sc = new Scanner(System.in);

        // Prompt the user to enter numbers.
        System.out.print("Input : ");

        // Initialise the sum variable to zero.
        int sum = 0;

        // Run the loop continuously until a negative number is entered.
        while (true) {

            // Read the next number entered by the user.
            int num = sc.nextInt();

            // Check whether the entered number is non-negative.
            if (num >= 0) {

                // Add the number to the running sum.
                sum += num;

                // Check whether the entered number is negative.
            } else if (num < 0) {

                // Terminate the loop when a negative number is entered.
                break;
            }
        }

        // Display the calculated sum.
        System.out.print("sum : " + sum);

        // Close the Scanner object.
        sc.close();
    }
}
