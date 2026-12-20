
package javaControlFlow.Level_2;

/*
 * Question 7 - Calculate BMI and determine the weight status.
 * Input: Weight in kilograms and height in centimetres.
 * Output: BMI value and corresponding weight status.
 * Hint => Convert height from centimetres to metres before calculation.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class BMICalculator {
    public static void main(String[] args) {

        // Create a Scanner object.
        Scanner input = new Scanner(System.in);

        // Get the person's weight.
        System.out.print("Enter weight in kilograms: ");
        double weight = input.nextDouble();

        // Get the person's height.
        System.out.print("Enter height in centimetres: ");
        double heightInCm = input.nextDouble();

        // Validate the entered values.
        if (weight <= 0 || heightInCm <= 0) {
            System.out.println("Invalid weight or height.");
        } else {

            // Convert height from centimetres to metres.
            double heightInM = heightInCm / 100.0;

            // Calculate BMI.
            double bmi = weight / (heightInM * heightInM);

            // Display the BMI value.
            System.out.printf("Your BMI is: %.2f%n", bmi);

            // Determine the weight status.
            if (bmi < 18.5) {
                System.out.println("Status: Underweight");
            } else if (bmi < 25) {
                System.out.println("Status: Normal weight");
            } else if (bmi < 30) {
                System.out.println("Status: Overweight");
            } else {
                System.out.println("Status: Obese");
            }
        }

        // Close the Scanner object.
        input.close();
    }
}
