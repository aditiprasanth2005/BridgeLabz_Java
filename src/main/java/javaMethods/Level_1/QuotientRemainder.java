
package javaMethods.Level_1;

/*
 * Question 9 - Find quotient and remainder of two numbers.
 * Input: Number and divisor.
 * Output: Quotient and remainder.
 * Hint => Use / for quotient and % for remainder.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class QuotientRemainder {

    // Method to calculate quotient and remainder.
    public static int[] findRemainderAndQuotient(int number, int divisor) {

        // Calculate quotient.
        int quotient = number / divisor;

        // Calculate remainder.
        int remainder = number % divisor;

        // Store both results in an array.
        int[] result = {quotient, remainder};

        // Return the array.
        return result;
    }

    public static void main(String[] args) {

        // Create a Scanner object.
        Scanner input = new Scanner(System.in);

        // Get two numbers.
        System.out.print("Enter number: ");
        int number = input.nextInt();

        System.out.print("Enter divisor: ");
        int divisor = input.nextInt();

        // Check whether divisor is zero.
        if (divisor == 0) {
            System.out.println("Division by zero is not possible.");
        } else {

            // Call the method.
            int[] result = findRemainderAndQuotient(number, divisor);

            // Display the results.
            System.out.println("Quotient: " + result[0]);
            System.out.println("Remainder: " + result[1]);
        }

        // Close the Scanner.
        input.close();
    }
}