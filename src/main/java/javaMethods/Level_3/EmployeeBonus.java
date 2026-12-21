package javaMethods.Level_3;

/*
 * Question 11 - Employee Bonus Calculation
 * Input: Random salary and years of service for 10 employees
 * Output: Old salary, new salary, bonus and totals
 * Hint => Use a 2D array and Math.random().
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class EmployeeBonus {

    static double[][] generateEmployeeData() {

        double[][] employees = new double[10][2];

        for (int i = 0; i < 10; i++) {

            // Generate a 5-digit salary
            employees[i][0] = (int) (Math.random() * 90000) + 10000;

            // Generate years of service between 1 and 10
            employees[i][1] = (int) (Math.random() * 10) + 1;
        }

        return employees;
    }

    static double[][] calculateBonus(double[][] employees) {

        double[][] results = new double[10][2];

        for (int i = 0; i < 10; i++) {

            double salary = employees[i][0];
            double years = employees[i][1];

            double bonusRate;

            if (years > 5) {
                bonusRate = 0.05;
            } else {
                bonusRate = 0.02;
            }

            double bonus = salary * bonusRate;

            results[i][0] = salary + bonus;
            results[i][1] = bonus;
        }

        return results;
    }

    static void displayReport(double[][] employees, double[][] results) {

        double oldTotal = 0;
        double newTotal = 0;
        double bonusTotal = 0;

        System.out.println("Employee\tOld Salary\tYears\tNew Salary\tBonus");

        for (int i = 0; i < 10; i++) {

            oldTotal += employees[i][0];
            newTotal += results[i][0];
            bonusTotal += results[i][1];

            System.out.println(
                    (i + 1) + "\t\t" +
                            employees[i][0] + "\t\t" +
                            employees[i][1] + "\t" +
                            results[i][0] + "\t\t" +
                            results[i][1]
            );
        }

        System.out.println("\nTotal Old Salary: " + oldTotal);
        System.out.println("Total New Salary: " + newTotal);
        System.out.println("Total Bonus: " + bonusTotal);
    }

    public static void main(String[] args) {

        double[][] employees = generateEmployeeData();

        double[][] results = calculateBonus(employees);

        displayReport(employees, results);
    }
}