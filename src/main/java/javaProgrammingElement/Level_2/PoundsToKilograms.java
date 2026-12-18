
package javaProgrammingElement.Level_2;

/*
 * Question 12 - Write a program to convert weight
 * from pounds to kilograms.
 *
 * Input: Weight in pounds.
 * Output: Weight in pounds and kilograms.
 * Hint => Kilograms = Pounds / 2.2.
 *
 * Author: Aditi Prasanth
 * Date: 18/12/2026
 */

import java.util.Scanner;

public class PoundsToKilograms {
    public static void main(String[] args) {

        // Create a Scanner object to accept user input.
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter the weight in pounds.
        System.out.print("Enter weight in pounds : ");

        // Store the weight entered by the user in pounds.
        double pounds = sc.nextDouble();

        // Convert the weight from pounds into kilograms.
        double kg = pounds / 2.2;

        // Display the weight in pounds.
        System.out.println("Weight in pounds : " + pounds);

        // Display the weight in kilograms.
        System.out.println("Weight in kilograms : " + kg);
    }
}
