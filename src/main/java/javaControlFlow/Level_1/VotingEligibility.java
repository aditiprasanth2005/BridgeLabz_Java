
package javaControlFlow.Level_1;

/*
 * Question 5 - Check whether a person is eligible to vote.
 *
 * Input: Age of the person entered by the user.
 * Output: Display whether the person is eligible to vote.
 *
 * Hint => Use an if-else statement to check whether
 * the person's age is greater than or equal to 18.
 *
 * Author: Aditi Prasanth
 * Date: 19/12/2026
 */

import java.util.Scanner;

public class VotingEligibility {
    public static void main(String[] args) {

        // Create a Scanner object to accept user input.
        Scanner sc = new Scanner(System.in);

        // Prompt the user to enter their age.
        System.out.print("Input : ");

        // Read the age entered by the user.
        int age = sc.nextInt();

        // Check whether the person's age is 18 or above.
        if (age >= 18) {

            // Display the message if the person is eligible to vote.
            System.out.print("The person is eligible to vote.");

        } else {

            // Display the message if the person is not eligible to vote.
            System.out.print("The person is not eligible to vote.");
        }

        // Close the Scanner object.
        sc.close();
    }
}
