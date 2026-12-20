
package javaControlFlow.Level_3;

/*
 * Question 1 - Check whether a number is an Armstrong number.
 * Input: A positive integer.
 * Output: Whether the number is an Armstrong number or not.
 * Hint => Extract each digit using % 10, cube it and add it to sum.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {

        // Create a Scanner object.
        Scanner input = new Scanner(System.in);

        // Get the number from the user.
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Preserve the original number for comparison.
        int originalNumber = number;

        // Create a temporary variable to extract digits.
        int temp = number;

        // Initialize the sum of cubes.
        int sum = 0;

        // Validate the input.
        if (number < 0) {
            System.out.println("Please enter a non-negative number.");
        } else {

            // Extract each digit until the number becomes zero.
            while (temp != 0) {

                // Get the last digit using modulus.
                int digit = temp % 10;

                // Calculate the cube of the digit and add it to sum.
                sum += digit * digit * digit;

                // Remove the last digit using integer division.
                temp = temp / 10;
            }

            // Compare the sum with the original number.
            if (sum == originalNumber) {
                System.out.println(originalNumber + " is an Armstrong Number.");
            } else {
                System.out.println(originalNumber + " is not an Armstrong Number.");
            }
        }

        // Close the Scanner object.
        input.close();
    }
}
