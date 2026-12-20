
package javaControlFlow.Level_2;

/*
 * Question 10 - Calculate the power of a number.
 * Input: Base number and power.
 * Output: Result of base raised to the given power.
 * Hint => Multiply the result by the number in every iteration.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class PowerCalculator {
    public static void main(String[] args) {

        // Create a Scanner object.
        Scanner input = new Scanner(System.in);

        // Get the base number.
        System.out.print("Enter the number: ");
        int number = input.nextInt();

        // Get the power.
        System.out.print("Enter the power: ");
        int power = input.nextInt();

        // Initialize the result to 1.
        int result = 1;

        // Validate the power.
        if (power < 0) {
            System.out.println("Please enter a non-negative power.");
        } else {

            // Multiply the number repeatedly for the given power.
            for (int i = 1; i <= power; i++) {
                result = result * number;
            }

            // Display the calculated power.
            System.out.println(number + " raised to " + power +
                    " = " + result);
        }

        // Close the Scanner object.
        input.close();
    }
}
