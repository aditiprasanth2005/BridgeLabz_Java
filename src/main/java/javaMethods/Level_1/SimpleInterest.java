
package javaMethods.Level_1;

/*
 * Question 1 - Calculate Simple Interest using a method.
 * Input: Principal, rate and time.
 * Output: Simple interest.
 * Hint => Create a method that accepts principal, rate and time.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class SimpleInterest {

    // Method to calculate simple interest.
    public static double calculateSimpleInterest(double principal, double rate, double time) {

        // Calculate simple interest.
        double interest = (principal * rate * time) / 100;

        // Return the calculated interest.
        return interest;
    }

    public static void main(String[] args) {

        // Create a Scanner object.
        Scanner input = new Scanner(System.in);

        // Get principal, rate and time.
        System.out.print("Enter principal: ");
        double principal = input.nextDouble();

        System.out.print("Enter rate: ");
        double rate = input.nextDouble();

        System.out.print("Enter time: ");
        double time = input.nextDouble();

        // Call the method.
        double interest = calculateSimpleInterest(principal, rate, time);

        // Display the result.
        System.out.println("The Simple Interest is " + interest
                + " for Principal " + principal
                + ", Rate of Interest " + rate
                + " and Time " + time);

        // Close the Scanner.
        input.close();
    }
}
