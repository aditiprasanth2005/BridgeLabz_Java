
package javaProgrammingElement.Level_2;

/*
 * Question 5 - Write a program to convert temperature
 * from Fahrenheit to Celsius.
 *
 * Input: Temperature in Fahrenheit.
 * Output: Temperature in Celsius.
 * Hint => Use the formula C = (F - 32) * 5/9.
 *
 * Author: Aditi Prasanth
 * Date: 18/12/2026
 */

import java.util.Scanner;

public class FahrenheitToCelsius {
    public static void main(String[] args) {

        // Create a Scanner object to accept user input.
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter the temperature in Fahrenheit.
        System.out.println("Enter the temperature in Fahrenheit :");

        // Store the temperature in Fahrenheit.
        double Fahrenheit = sc.nextDouble();

        // Convert Fahrenheit into Celsius using the conversion formula.
        double celsius = (Fahrenheit - 32) * (5.0/9.0) ;

        // Display the temperature in Celsius.
        System.out.println("Temperature in Fahrenheit :" + celsius);

        // Close the Scanner object.
        sc.close();
    }
}
