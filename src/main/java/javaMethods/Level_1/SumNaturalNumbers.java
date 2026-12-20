
package javaMethods.Level_1;

/*
 * Question 7 - Find the sum of n natural numbers using a loop.
 * Input: A positive integer n.
 * Output: Sum of natural numbers from 1 to n.
 * Hint => Create a method that calculates the sum using a loop.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class SumNaturalNumbers {

    // Method to calculate sum of natural numbers.
    public static int calculateSum(int number) {

        // Initialize the sum.
        int sum = 0;

        // Add natural numbers from 1 to number.
        for (int i = 1; i <= number; i++) {
            sum = sum + i;
        }

        // Return the sum.
        return sum;
    }

    public static void main(String[] args) {

        // Create a Scanner object.
        Scanner input = new Scanner(System.in);

        // Get the number.
        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        // Validate the number.
        if (number <= 0) {
            System.out.println("Invalid number.");
        } else {

            // Call the method.
            int result = calculateSum(number);

            // Display the result.
            System.out.println("Sum of natural numbers: " + result);
        }

        // Close the Scanner.
        input.close();
    }
}
