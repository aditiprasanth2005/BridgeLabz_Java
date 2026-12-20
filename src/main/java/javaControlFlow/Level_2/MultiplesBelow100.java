
package javaControlFlow.Level_2;

/*
 * Question 12 - Find all multiples of a number below 100.
 * Input: A positive integer.
 * Output: All multiples of the number below 100.
 * Hint => Run a loop backwards from 100 to 1 and check i % number.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class MultiplesBelow100 {
    public static void main(String[] args) {

        // Create a Scanner object.
        Scanner input = new Scanner(System.in);

        // Get the number from the user.
        System.out.print("Enter a positive number: ");
        int number = input.nextInt();

        // Validate the number to avoid division by zero.
        if (number <= 0) {
            System.out.println("Please enter a positive number.");
        } else {

            // Display the multiples below 100.
            System.out.println("Multiples of " + number + " below 100:");

            // Check numbers from 100 down to 1.
            for (int i = 100; i >= 1; i--) {

                // A multiple is divisible by the given number.
                if (i % number == 0) {
                    System.out.println(i);
                }
            }
        }

        // Close the Scanner object.
        input.close();
    }
}
