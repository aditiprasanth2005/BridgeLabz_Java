
package javaMethods.Level_1;

/*
 * Question 5 - Check whether a number is positive, negative or zero.
 * Input: An integer.
 * Output: -1, 1 or 0 based on the number.
 * Hint => Create a method that returns the required value.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class NumberCheck {

    // Method to check the number.
    public static int checkNumber(int number) {

        // Return -1 for negative numbers.
        if (number < 0) {
            return -1;
        }

        // Return 1 for positive numbers.
        else if (number > 0) {
            return 1;
        }

        // Return 0 if the number is zero.
        else {
            return 0;
        }
    }

    public static void main(String[] args) {

        // Create a Scanner object.
        Scanner input = new Scanner(System.in);

        // Get a number.
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Call the method.
        int result = checkNumber(number);

        // Display the result.
        if (result == -1) {
            System.out.println("Negative number.");
        } else if (result == 1) {
            System.out.println("Positive number.");
        } else {
            System.out.println("Zero.");
        }

        // Close the Scanner.
        input.close();
    }
}
