
package javaControlFlow.Level_1;

/*
 * Question 10 - Calculate the sum of numbers entered by the user
 * until zero is entered.
 *
 * Input: A sequence of integers entered by the user.
 * Output: Sum of the entered positive numbers until zero is entered.
 *
 * Hint => Use a while loop with break to stop when the input is zero.
 *
 * Author: Aditi Prasanth
 * Date: 19/12/2026
 */

import java.util.Scanner;

public class SumUntilZero {
    public static void main(String[] args) {

        // Create a Scanner object to accept user input.
        Scanner sc = new Scanner(System.in);

        // Prompt the user to enter numbers.
        System.out.print("Input : ");

        // Initialise the sum variable to zero.
        int sum = 0;

        // Run the loop continuously until the break statement is executed.
        while (true) {

            // Read the next number entered by the user.
            int num = sc.nextInt();

            // Check whether the entered number is positive.
            if (num > 0) {

                // Add the positive number to the running sum.
                sum += num;

                // Check whether the entered number is zero.
            } else if (num == 0) {

                // Terminate the loop when zero is entered.
                break;
            }
        }

        // Display the calculated sum.
        System.out.print("sum : " + sum);

        // Close the Scanner object.
        sc.close();
    }
}
