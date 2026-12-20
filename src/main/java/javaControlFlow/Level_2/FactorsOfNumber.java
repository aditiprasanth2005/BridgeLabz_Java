
package javaControlFlow.Level_2;

/*
 * Question 11 - Find the factors of a number.
 * Input: A positive integer.
 * Output: All factors of the number other than itself.
 * Hint => Check divisibility from 1 to number - 1.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class FactorsOfNumber {
    public static void main(String[] args) {

        // Create a Scanner object.
        Scanner input = new Scanner(System.in);

        // Get the number from the user.
        System.out.print("Enter a positive number: ");
        int number = input.nextInt();

        // Validate the number.
        if (number <= 0) {
            System.out.println("Please enter a positive number.");
        } else {

            // Display the factors.
            System.out.println("Factors of " + number + " are:");

            // Check every number from 1 to number - 1.
            for (int i = 1; i < number; i++) {

                // Check whether i divides the number exactly.
                if (number % i == 0) {
                    System.out.println(i);
                }
            }
        }

        // Close the Scanner object.
        input.close();
    }
}
