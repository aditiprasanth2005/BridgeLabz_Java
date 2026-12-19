
package javaControlFlow.Level_1;

/*
 * Question 3 - Find the largest among three numbers.
 *
 * Input: Three integers entered by the user.
 * Output: Display the largest among the three numbers.
 *
 * Hint => Use if-else-if statements and relational operators
 * to compare all three numbers.
 *
 * Author: Aditi Prasanth
 * Date: 19/12/2026
 */

import java.util.Scanner;

public class LargestOfThree {
    public static void main(String[] args) {

        // Create a Scanner object to accept user input.
        Scanner sc = new Scanner(System.in);

        // Prompt the user to enter three numbers.
        System.out.println("Input : ");

        // Read the first number.
        int a = sc.nextInt();

        // Read the second number.
        int b = sc.nextInt();

        // Read the third number.
        int c = sc.nextInt();

        // Check whether the first number is greater than or equal to both other numbers.
        if (a >= b && a >= c) {

            // Display the first number as the largest.
            System.out.println(a + " is the largest number");

            // Check whether the second number is greater than or equal to both other numbers.
        } else if (b >= a && b >= c) {

            // Display the second number as the largest.
            System.out.println(b + " is the largest number");

        } else {

            // Display the third number as the largest.
            System.out.println(c + " is the largest number");
        }

        // Close the Scanner object.
        sc.close();
    }
}
