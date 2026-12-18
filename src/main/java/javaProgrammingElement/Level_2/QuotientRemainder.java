
package javaProgrammingElement.Level_2;

/*
 * Question 1 - Write a program to take two numbers as input
 * and calculate their quotient and remainder.
 *
 * Input: Dividend and Divisor
 * Output: Quotient and Remainder
 * Hint => Use / to calculate quotient and % to calculate remainder.
 *
 * Author: Aditi Prasanth
 * Date: 18/12/2026
 */

import java.util.Scanner ;

public class QuotientRemainder {
    public static void main(String[] args){

        // Create a Scanner object to accept user input.
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter the dividend.
        System.out.println("Enter the Dividend :");

        // Store the dividend entered by the user.
        int firstNumber = sc.nextInt();

        // Ask the user to enter the divisor.
        System.out.println("Enter the Divisor :");

        // Store the divisor entered by the user.
        int secondNumber = sc.nextInt();

        // Calculate the quotient using integer division.
        int quotient = firstNumber/secondNumber;

        // Calculate the remainder using the modulus operator.
        int remainder = firstNumber%secondNumber;

        // Display the calculated quotient.
        System.out.println("Quotient = " + quotient);

        // Display the calculated remainder.
        System.out.println("Remainder = " + remainder);

        // Close the Scanner object.
        sc.close();
    }
}
