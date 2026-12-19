
package javaControlFlow.Level_1;

/*
 * Question 16 - Print all odd and even numbers between 1
 * and the number entered by the user.
 *
 * Input: A positive integer entered by the user.
 * Output: Display all even numbers and odd numbers separately.
 *
 * Hint => Use for loops and the modulus operator (%) to identify
 * whether a number is odd or even.
 *
 * Author: Aditi Prasanth
 * Date: 19/12/2026
 */

import java.util.Scanner;

public class OddEvenNumbers {
    public static void main(String[] args) {

        // Create a Scanner object to accept user input.
        Scanner sc = new Scanner(System.in);

        // Prompt the user to enter a number.
        System.out.print("Input : ");

        // Read the upper limit entered by the user.
        int n = sc.nextInt();

        // Display the heading for even numbers.
        System.out.print("Even : ");

        // Iterate from 1 to the entered number.
        for (int i = 1; i <= n; i++) {

            // Check whether the current number is divisible by 2.
            if (i % 2 == 0) {

                // Print the even number on the same line.
                System.out.print(" " + i);
            }
        }

        // Move to the next line after printing even numbers.
        System.out.println(" ");

        // Display the heading for odd numbers.
        System.out.print("Odd : ");

        // Iterate from 1 to the entered number.
        for (int i = 1; i <= n; i++) {

            // Check whether the current number is not divisible by 2.
            if (i % 2 != 0) {

                // Print the odd number on the same line.
                System.out.print(" " + i);
            }
        }

        // Close the Scanner object.
        sc.close();
    }
}
