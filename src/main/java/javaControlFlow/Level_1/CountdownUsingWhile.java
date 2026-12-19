
package javaControlFlow.Level_1;

/*
 * Question 8 - Print a countdown from a given number to 1 using a while loop.
 *
 * Input: A positive integer entered by the user.
 * Output: Display numbers in descending order from the given number to 1.
 *
 * Hint => Use a while loop and decrement the number in every iteration.
 *
 * Author: Aditi Prasanth
 * Date: 19/12/2026
 */

import java.util.Scanner;

public class CountdownUsingWhile {
    public static void main(String[] args){

        // Create a Scanner object to accept user input.
        Scanner sc = new Scanner(System.in);

        // Prompt the user to enter a number.
        System.out.print("Input : ");

        // Read the number entered by the user.
        int num = sc.nextInt();

        // Repeat the loop until the number becomes zero.
        while (num != 0){

            // Display the current number.
            System.out.println(num);

            // Decrement the number by 1.
            num--;
        }

        // Close the Scanner object.
        sc.close();
    }
}
