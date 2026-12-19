
package javaControlFlow.Level_1;

/*
 * Question 1 - Check whether a given number is divisible by 5.
 *
 * Input: An integer entered by the user.
 * Output: Whether the number is divisible by 5.
 *
 * Hint => Use the modulus (%) operator to check the remainder.
 *
 * Author: Aditi Prasanth
 * Date: 19/12/2026
 */

import java.util.Scanner;

public class DivisibilityCheck {
    public static void main(String[] args) {

        // Create a Scanner object to accept user input.
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter a number.
        System.out.print("Input : ");

        // Read the integer entered by the user.
        int num = sc.nextInt();

        // Calculate the remainder when the number is divided by 5.
        int check = num % 5;

        // Check whether the remainder is zero.
        if (check == 0) {

            // Display the result if the number is divisible by 5.
            System.out.println("Output : " + num + " is divisible by 5");

        } else {

            // Display the result if the number is not divisible by 5.
            System.out.println("Output : " + num + " is not divisible by 5");
        }

        // Close the Scanner object.
        sc.close();
    }
}
