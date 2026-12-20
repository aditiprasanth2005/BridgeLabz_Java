
package javaArray.Level_2;

/*
 * Question 1 - Calculate bonus for 10 employees.
 * Input: Salary and years of service of 10 employees.
 * Output: Bonus, total bonus, old salary and new salary.
 * Hint => More than 5 years: 5% bonus; 5 years or less: 2%.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class EmployeeBonus {
    public static void main(String[] args) {

        // Create a Scanner object.
        Scanner input = new Scanner(System.in);

        // Create arrays to store employee details.
        double[] salary = new double[10];
        double[] service = new double[10];
        double[] bonus = new double[10];
        double[] newSalary = new double[10];

        // Initialize total values.
        double totalBonus = 0;
        double totalOldSalary = 0;
        double totalNewSalary = 0;

        // Get salary and service years of each employee.
        for (int i = 0; i < salary.length; i++) {

            System.out.println("Employee " + (i + 1));

            // Get valid salary.
            System.out.print("Enter salary: ");
            salary[i] = input.nextDouble();

            // Get valid years of service.
            System.out.print("Enter years of service: ");
            service[i] = input.nextDouble();

            // Repeat input if invalid values are entered.
            if (salary[i] <= 0 || service[i] < 0) {
                System.out.println("Invalid input. Enter details again.");
                i--;
            }
        }

        // Calculate bonus and new salary.
        for (int i = 0; i < salary.length; i++) {

            // Calculate bonus based on years of service.
            if (service[i] > 5) {
                bonus[i] = salary[i] * 0.05;
            } else {
                bonus[i] = salary[i] * 0.02;
            }

            // Calculate new salary.
            newSalary[i] = salary[i] + bonus[i];

            // Calculate total amounts.
            totalBonus = totalBonus + bonus[i];
            totalOldSalary = totalOldSalary + salary[i];
            totalNewSalary = totalNewSalary + newSalary[i];
        }

        // Display employee details.
        for (int i = 0; i < salary.length; i++) {
            System.out.println("\nEmployee " + (i + 1));
            System.out.println("Old Salary: " + salary[i]);
            System.out.println("Bonus: " + bonus[i]);
            System.out.println("New Salary: " + newSalary[i]);
        }

        // Display company totals.
        System.out.println("\nTotal Bonus: " + totalBonus);
        System.out.println("Total Old Salary: " + totalOldSalary);
        System.out.println("Total New Salary: " + totalNewSalary);

        // Close the Scanner.
        input.close();
    }
}
