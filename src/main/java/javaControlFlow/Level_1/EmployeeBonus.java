
package javaControlFlow.Level_1;

/*
 * Question 17 - Calculate the bonus of an employee based
 * on their years of service.
 *
 * Input: Employee salary and years of service.
 * Output: Bonus amount.
 *
 * Hint => Employees with more than 5 years of service
 * receive a 5% bonus.
 *
 * Author: Aditi Prasanth
 * Date: 19/12/2026
 */

import java.util.Scanner;

public class EmployeeBonus {
    public static void main(String[] args) {

        // Create a Scanner object to accept user input.
        Scanner sc = new Scanner(System.in);

        // Prompt the user to enter the employee's salary.
        System.out.print("Salary : ");

        // Read the employee's salary.
        double salary = sc.nextDouble();

        // Prompt the user to enter years of service.
        System.out.print("Years : ");

        // Read the employee's years of service.
        double years = sc.nextDouble();

        // Check whether the employee has more than 5 years of service.
        if (years > 5) {

            // Calculate 5% of the employee's salary as bonus.
            double bonus = (5.0 / 100.0) * salary;

            // Display the calculated bonus.
            System.out.print("Bonus : " + bonus);

        } else {

            // Display zero bonus if service is 5 years or less.
            System.out.print("Bonus : 0");
        }

        // Close the Scanner object.
        sc.close();
    }
}
