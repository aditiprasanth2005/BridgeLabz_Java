
package javaControlFlow.Level_3;

/*
 * Question 2 - Count the number of digits in an integer.
 * Input: An integer number.
 * Output: Total number of digits.
 * Hint => Remove the last digit using / 10 and increment count.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class CountDigits {
    public static void main(String[] args) {

        // Create a Scanner object.
        Scanner input = new Scanner(System.in);

        // Get the number from the user.
        System.out.print("Enter an integer: ");
        int number = input.nextInt();

        // Initialize the digit counter.
        int count = 0;

        // Special case: zero has one digit.
        if (number == 0) {
            count = 1;
        } else {

            // Repeat until the number becomes zero.
            while (number != 0) {

                // Remove the last digit.
                number = number / 10;

                // Increase the count.
                count++;
            }
        }

        // Display the number of digits.
        System.out.println("Number of digits: " + count);

        // Close the Scanner.
        input.close();
    }
}
