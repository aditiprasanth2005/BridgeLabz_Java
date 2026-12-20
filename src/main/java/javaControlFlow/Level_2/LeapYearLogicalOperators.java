package javaControlFlow.Level_2;

/*
 * Question 2 - Check whether a given year is a leap year
 * using logical operators in a single condition.
 *
 * Input: A year entered by the user.
 * Output: Whether the year is a leap year or not.
 *
 * Hint => Use && (AND) and || (OR) operators.
 *
 * Author: Aditi Prasanth
 * Date: 19/12/2026
 */

import java.util.Scanner;

public class LeapYearLogicalOperators {
    public static void main(String[] args) {

        // Create a Scanner object to accept user input.
        Scanner sc = new Scanner(System.in);

        // Prompt the user to enter a year.
        System.out.print("Input : ");

        // Read the year entered by the user.
        int year = sc.nextInt();

        // Check whether the year satisfies either leap-year condition.
        boolean isLeap = (year % 400 == 0 || year % 4 == 0 && year % 100 != 0);

        // Check the Boolean result and display the appropriate message.
        if (isLeap == true) {
            System.out.println("Its a leap year !");
        } else {
            System.out.println("Its not a leap year !");
        }

        // Close the Scanner object.
        sc.close();
    }
}