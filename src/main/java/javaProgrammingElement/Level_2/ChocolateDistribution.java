
package javaProgrammingElement.Level_2;

/*
 * Question 10 - Write a program to distribute N chocolates
 * equally among M children and calculate the remaining chocolates.
 *
 * Input: Number of chocolates and number of children.
 * Output: Chocolates per child and remaining chocolates.
 * Hint => Use / to calculate quotient and % to calculate remainder.
 *
 * Author: Aditi Prasanth
 * Date: 18/12/2026
 */

import java.util.Scanner;

public class ChocolateDistribution {
    public static void main(String[] args) {

        // Create a Scanner object to accept user input.
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter the dividend.
        System.out.println("Enter number of chocolates :");

        // Store the dividend entered by the user.
        int chocolates = sc.nextInt();

        // Ask the user to enter the divisor.
        System.out.println("Enter number of children :");

        // Store the divisor entered by the user.
        int children = sc.nextInt();

        // Calculate the quotient using integer division.
        int chocolatesPerChild = chocolates / children;

        // Calculate the remainder using the modulus operator.
        int remainingChocolates = chocolates % children;

        // Display the calculated quotient.
        System.out.println("Chocolates per child = " + chocolatesPerChild);

        // Display the calculated remainder.
        System.out.println("Remaining chocolates = " + remainingChocolates);

        // Close the Scanner object.
        sc.close();
    }
}