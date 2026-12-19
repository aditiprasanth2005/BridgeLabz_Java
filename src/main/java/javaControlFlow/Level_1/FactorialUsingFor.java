
package javaControlFlow.Level_1;

/*
 * Question 15 - Calculate the factorial of a given number
 * using a for loop.
 *
 * Input: A non-negative integer entered by the user.
 * Output: Factorial of the given number.
 *
 * Hint => Use a for loop to multiply the number by all
 * positive integers from n down to 1.
 *
 * Author: Aditi Prasanth
 * Date: 19/12/2026
 */

import java.util.Scanner;

public class FactorialUsingFor {
    public static void main(String[] args) {

        // Create a Scanner object to accept user input.
        Scanner sc = new Scanner(System.in);

        // Prompt the user to enter a number.
        System.out.print("Input : ");

        // Read the number entered by the user.
        int input = sc.nextInt();

        // Initialise product to 1 because factorial uses multiplication.
        int product = 1;

        // Start from input, continue while i is positive, and decrement i.
        for (int i = input; i > 0; i--) {

            // Multiply the current value of i with the product.
            product = product * i;
        }

        // Display the calculated factorial.
        System.out.print("product : " + product);

        // Close the Scanner object.
        sc.close();
    }
}
