
package javaControlFlow.Level_1;

/*
 * Question 9 - Print a countdown from a given number to 1 using a for loop.
 *
 * Input: A positive integer entered by the user.
 * Output: Display numbers in descending order from the given number to 1.
 *
 * Hint => Use a for loop with initialization, condition and decrement.
 *
 * Author: Aditi Prasanth
 * Date: 19/12/2026
 */

import java.util.Scanner;

public class CountdownUsingFor {
    public static void main(String[] args){

        // Create a Scanner object to accept user input.
        Scanner sc = new Scanner(System.in);

        // Prompt the user to enter a number.
        System.out.print("Input : ");

        // Read the number entered by the user.
        int num = sc.nextInt();

        // Initialize the loop counter, check the condition and decrement it.
        for (int i = num; i != 0; i--){

            // Display the current value of i.
            System.out.println( i );

            // Decrement i by 1.
            i--;
        }

        // Close the Scanner object.
        sc.close();
    }
}
