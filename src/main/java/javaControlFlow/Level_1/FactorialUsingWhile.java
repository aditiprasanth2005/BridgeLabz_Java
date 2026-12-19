
package javaControlFlow.Level_1;

/*
 * Question 14 - Calculate the factorial of a given number
 * using a while loop.
 *
 * Input: A non-negative integer entered by the user.
 * Output: Factorial of the given number.
 *
 * Hint => Use a while loop and multiply the number repeatedly
 * until it becomes 1.
 *
 * Author: Aditi Prasanth
 * Date: 19/12/2026
 */

import java.util.Scanner;

public class FactorialUsingWhile {
    public static void main(String[] args) {

        // Create a Scanner object to accept user input.
        Scanner sc = new Scanner(System.in);

        // Prompt the user to enter a number.
        System.out.print("Input : ");

        // Read the number entered by the user.
        int input = sc.nextInt();

        // Initialise product to 1 because factorial uses multiplication.
        int product = 1;

        // Repeat the loop while the input is greater than 1.
        while (input > 1) {

            // Multiply the current input with the product.
            product = product * input;

            // Decrement the input by 1.
            input--;
        }

        // Display the calculated factorial.
        System.out.print("product : " + product);

        // Close the Scanner object.
        sc.close();
    }
}
