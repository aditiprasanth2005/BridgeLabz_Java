
package javaControlFlow.Level_1;

/*
 * Question 4 - Calculate the sum of the first n natural numbers.
 *
 * Input: A positive integer entered by the user.
 * Output: Sum of the first n natural numbers.
 *
 * Hint => Use the mathematical formula n * (n + 1) / 2
 * to calculate the sum.
 *
 * Author: Aditi Prasanth
 * Date: 19/12/2026
 */

import java.util.Scanner;

public class SumOfNaturalNumbers {
    public static void main(String[] args) {

        // Create a Scanner object to accept user input.
        Scanner sc = new Scanner(System.in);

        // Prompt the user to enter a number.
        System.out.print("Input : ");

        // Read the number entered by the user.
        int input = sc.nextInt();

        // Check whether the input is a positive natural number.
        if (input > 0) {

            // Calculate the sum using the formula n * (n + 1) / 2.
            int sum = (input * (input + 1)) / 2;

            // Display the calculated sum.
            System.out.print("The sum of " + input + " natural numbers is " + sum);

        } else {

            // Display a message if the input is not a positive natural number.
            System.out.print("the input is not a natural number !");
        }

        // Close the Scanner object.
        sc.close();
    }
}
