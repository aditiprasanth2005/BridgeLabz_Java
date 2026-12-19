
package javaControlFlow.Level_1;

/*
 * Question 18 - Display the multiplication table of a number
 * from 6 to 9.
 *
 * Input: An integer entered by the user.
 * Output: Multiplication table from 6 to 9.
 *
 * Hint => Use a for loop from 6 to 9 and multiply
 * the entered number by the loop variable.
 *
 * Author: Aditi Prasanth
 * Date: 19/12/2026
 */

import java.util.Scanner;

public class MultiplicationTableSixToNine {
    public static void main(String[] args) {

        // Create a Scanner object to accept user input.
        Scanner sc = new Scanner(System.in);

        // Prompt the user to enter a number.
        System.out.print("Input : ");

        // Read the number entered by the user.
        int n = sc.nextInt();

        // Iterate from 6 to 9 to generate the multiplication table.
        for (int i = 6; i <= 9; i++) {

            // Calculate the product of the number and loop variable.
            int product = n * i;

            // Display the multiplication expression and result.
            System.out.println(n + " * " + i + " = " + product);
        }

        // Close the Scanner object.
        sc.close();
    }
}
