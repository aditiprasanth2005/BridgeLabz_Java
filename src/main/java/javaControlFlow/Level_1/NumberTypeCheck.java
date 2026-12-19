
package javaControlFlow.Level_1;

/*
 * Question 6 - Check whether a number is positive, negative or zero.
 *
 * Input: An integer entered by the user.
 * Output: Display whether the number is positive, negative or zero.
 *
 * Hint => Use if-else-if statements and relational operators
 * to check whether the number is greater than, equal to
 * or less than zero.
 *
 * Author: Aditi Prasanth
 * Date: 19/12/2026
 */

import java.util.Scanner;

public class NumberTypeCheck {
    public static void main(String[] args) {

        // Create a Scanner object to accept user input.
        Scanner sc = new Scanner(System.in);

        // Prompt the user to enter a number.
        System.out.print("Input : ");

        // Read the integer entered by the user.
        int num = sc.nextInt();

        // Check whether the number is greater than zero.
        if (num > 0) {

            // Display the message if the number is positive.
            System.out.print("Positive number");

            // Check whether the number is equal to zero.
        } else if (num == 0) {

            // Display the message if the number is zero.
            System.out.print("Zero");

        } else {

            // Display the message if the number is negative.
            System.out.print("Negative number");
        }

        // Close the Scanner object.
        sc.close();
    }
}
