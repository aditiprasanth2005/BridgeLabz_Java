
package javaProgrammingElement.Level_2;

/*
 * Question 6 - Write a program to calculate the total income
 * by adding the income and bonus.
 *
 * Input: Income and Bonus.
 * Output: Total Income.
 * Hint => Total Income = Income + Bonus.
 *
 * Author: Aditi Prasanth
 * Date: 18/12/2026
 */

import java.util.Scanner;

public class TotalIncome {
    public static void main(String[] args){

        // Create a Scanner object to accept user input.
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter the income.
        System.out.println("Enter the income :");

        // Store the income entered by the user.
        double income = sc.nextDouble();

        // Ask the user to enter the bonus.
        System.out.println("Enter the bonus :");

        // Store the bonus entered by the user.
        double bonus = sc.nextDouble();

        // Calculate the total income by adding income and bonus.
        double totalIncome = income+bonus;

        // Display the total income.
        System.out.println("The total income is :" + totalIncome);

        // Close the Scanner object.
        sc.close();
    }
}