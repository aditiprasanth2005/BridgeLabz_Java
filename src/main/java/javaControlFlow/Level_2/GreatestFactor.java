
package javaControlFlow.Level_2;

/*
 * Question 9 - Find the greatest factor of a number besides itself.
 * Input: A positive integer.
 * Output: Greatest factor other than the number itself.
 * Hint => Start checking from number - 1 and stop at the first factor.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class GreatestFactor {
    public static void main(String[] args) {

        // Create a Scanner object.
        Scanner input = new Scanner(System.in);

        // Get the number from the user.
        System.out.print("Enter a positive number: ");
        int number = input.nextInt();

        // Initialize the greatest factor.
        int greatestFactor = 1;

        // Validate the number.
        if (number <= 1) {
            System.out.println("Enter a number greater than 1.");
        } else {

            // Check factors from number - 1 down to 1.
            for (int i = number - 1; i >= 1; i--) {

                // Check whether i divides the number exactly.
                if (number % i == 0) {

                    // Store the first factor found.
                    greatestFactor = i;

                    // Stop because this is the greatest factor.
                    break;
                }
            }

            // Display the greatest factor.
            System.out.println("Greatest factor of " + number +
                    " besides itself is: " + greatestFactor);
        }

        // Close the Scanner object.
        input.close();
    }
}
