
package javaProgrammingElement.Level_2;

/*
 * Question 4 - Write a program to convert temperature
 * from Celsius to Fahrenheit.
 *
 * Input: Temperature in Celsius.
 * Output: Temperature in Fahrenheit.
 * Hint => Use the formula F = (C * 9/5) + 32.
 *
 * Author: Aditi Prasanth
 * Date: 18/12/2026
 */

import java.util.Scanner;

public class CelsiusToFahrenheit {
    public static void main(String[] args) {

        // Create a Scanner object to accept user input.
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter the temperature in Celsius.
        System.out.println("Enter the temperature in Celsius :");

        // Store the temperature in Celsius.
        double celsius = sc.nextDouble();

        // Convert Celsius into Fahrenheit using the conversion formula.
        double fahrenheit = (celsius *(9.0/5.0)) + 32;

        // Display the temperature in Fahrenheit.
        System.out.println("Temperature in Fahrenheit :" + fahrenheit);

        // Close the Scanner object.
        sc.close();
    }
}
