
package javaControlFlow.Level_3;

/*
 * Question 4 - Check whether a number is an Abundant Number.
 * Input: A positive integer.
 * Output: Whether the number is abundant or not.
 * Hint => Find all proper divisors and calculate their sum.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class AbundantNumber {
    public static void main(String[] args) {

        // Create a Scanner object.
        Scanner input = new Scanner(System.in);

        // Get the number from the user.
        System.out.print("Enter a positive number: ");
        int number = input.nextInt();

        // Initialize the sum of proper divisors.
        int sum = 0;

        // Validate the number.
        if (number <= 0) {
            System.out.println("Please enter a positive number.");
        } else {

            // Check all numbers from 1 to number - 1.
            for (int i = 1; i < number; i++) {

                // Check whether i is a proper divisor.
                if (number % i == 0) {

                    // Add the divisor to the sum.
                    sum += i;
                }
            }

            // Compare the divisor sum with the original number.
            if (sum > number) {
                System.out.println(number + " is an Abundant Number.");
            } else {
                System.out.println(number + " is not an Abundant Number.");
            }

            // Display the sum of proper divisors.
            System.out.println("Sum of proper divisors: " + sum);
        }

        // Close the Scanner object.
        input.close();
    }
}
