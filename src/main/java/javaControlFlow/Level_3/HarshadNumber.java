
package javaControlFlow.Level_3;

/*
 * Question 3 - Check whether a number is a Harshad number.
 * Input: A positive integer.
 * Output: Whether the number is a Harshad number or not.
 * Hint => Find the sum of digits and check number % sum == 0.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class HarshadNumber {
    public static void main(String[] args) {

        // Create a Scanner object.
        Scanner input = new Scanner(System.in);

        // Get the number from the user.
        System.out.print("Enter a positive number: ");
        int number = input.nextInt();

        // Preserve the original number.
        int originalNumber = number;

        // Create a temporary variable to extract digits.
        int temp = number;

        // Initialize the sum of digits.
        int sum = 0;

        // Validate the number.
        if (number <= 0) {
            System.out.println("Please enter a positive number.");
        } else {

            // Extract each digit and calculate their sum.
            while (temp != 0) {

                // Get the last digit.
                int digit = temp % 10;

                // Add the digit to the sum.
                sum += digit;

                // Remove the last digit.
                temp = temp / 10;
            }

            // Check whether the original number is divisible by its digit sum.
            if (originalNumber % sum == 0) {
                System.out.println(originalNumber + " is a Harshad Number.");
            } else {
                System.out.println(originalNumber + " is not a Harshad Number.");
            }
        }

        // Close the Scanner object.
        input.close();
    }
}
