package javaMethods.Level_3;

/*
 * Question 11 - Employee Bonus Calculation
 * Input: Random salaries and years of service of 10 employees
 * Output: Old salary, new salary, bonus and total salary statistics
 * Hint => Use a 2D array to store salary and years of service.
 *         Employees with more than 5 years get 5% bonus, others get 2%.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class EmployeeBonus {

    // Method to generate random salaries and service years
    static int[][] generateEmployeeData() {

        int[][] employees = new int[10][2];

        for (int i = 0; i < 10; i++) {
            employees[i][0] = (int) (Math.random() * 90000) + 10000;
            employees[i][1] = (int) (Math.random() * 11);
        }

        return employees;
    }

    // Method to calculate new salary and bonus for each employee
    static double[][] calculateBonus(int[][] employees) {

        double[][] result = new double[10][2];

        for (int i = 0; i < 10; i++) {

            double bonusRate = employees[i][1] > 5 ? 0.05 : 0.02;
            double bonus = employees[i][0] * bonusRate;

            result[i][0] = employees[i][0] + bonus;
            result[i][1] = bonus;
        }

        return result;
    }

    // Method to display employee salaries and calculate totals
    static void displayReport(int[][] employees, double[][] result) {

        double oldTotal = 0;
        double newTotal = 0;
        double bonusTotal = 0;

        System.out.println("ID\tYears\tOld Salary\tNew Salary\tBonus");

        for (int i = 0; i < 10; i++) {

            oldTotal += employees[i][0];
            newTotal += result[i][0];
            bonusTotal += result[i][1];

            System.out.println((i + 1) + "\t" + employees[i][1] + "\t"
                    + employees[i][0] + "\t\t" + result[i][0]
                    + "\t\t" + result[i][1]);
        }

        System.out.println("\nTotal Old Salary: " + oldTotal);
        System.out.println("Total New Salary: " + newTotal);
        System.out.println("Total Bonus: " + bonusTotal);
    }

    public static void main(String[] args) {

        int[][] employees = generateEmployeeData();

        double[][] result = calculateBonus(employees);

        // Display the employee bonus report
        displayReport(employees, result);
    }
}