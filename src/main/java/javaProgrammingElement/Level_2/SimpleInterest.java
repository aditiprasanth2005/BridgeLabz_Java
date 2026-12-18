
package javaProgrammingElement.Level_2;

/*
 * Question 11 - Write a program to calculate Simple Interest
 * using Principal, Rate and Time values.
 *
 * Input: Principal amount, Rate of interest and Time in years.
 * Output: Simple Interest.
 * Hint => Simple Interest = Principal * Rate * Time / 100.
 *
 * Author: Aditi Prasanth
 * Date: 18/12/2026
 */

import java.util.Scanner;

public class SimpleInterest {
    public static void main(String[] args) {

        // Create a Scanner object to accept user input.
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter the principal amount.
        System.out.println("Enter principal amount : ");

        // Store the principal amount entered by the user.
        double principal = sc.nextDouble();

        // Ask the user to enter the rate of interest.
        System.out.println("Enter rate of interest : ");

        // Store the rate of interest entered by the user.
        double rate = sc.nextDouble();

        // Ask the user to enter the time period in years.
        System.out.println("Enter time in years : ");

        // Store the time period entered by the user.
        double time = sc.nextDouble();

        // Calculate simple interest using the formula.
        double simpleInterest = ( principal * rate * time )/100;

        // Display the calculated simple interest.
        System.out.println("Simple Interest : " + simpleInterest);

        // Close the Scanner object.
        sc.close();
    }
}
