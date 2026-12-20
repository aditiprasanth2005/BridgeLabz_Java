
package javaArray.Level_2;

/*
 * Question 6 - Calculate BMI of multiple people using arrays.
 * Input: Number of people, their weight and height.
 * Output: Height, weight, BMI and weight status.
 * Hint => Use separate arrays for weight, height, BMI and status.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class BMICalculatorArray {
    public static void main(String[] args) {

        // Create a Scanner object.
        Scanner input = new Scanner(System.in);

        // Get the number of people.
        System.out.print("Enter number of people: ");
        int number = input.nextInt();

        // Validate the number of people.
        if (number <= 0) {
            System.out.println("Invalid number.");
            input.close();
            return;
        }

        // Create arrays to store person details.
        double[] weight = new double[number];
        double[] height = new double[number];
        double[] bmi = new double[number];
        String[] status = new String[number];

        // Get weight and height of each person.
        for (int i = 0; i < number; i++) {

            // Get valid weight.
            System.out.print("Enter weight in kg for person " + (i + 1) + ": ");
            weight[i] = input.nextDouble();

            // Get valid height.
            System.out.print("Enter height in cm for person " + (i + 1) + ": ");
            height[i] = input.nextDouble();

            // Repeat input if values are invalid.
            if (weight[i] <= 0 || height[i] <= 0) {
                System.out.println("Invalid input. Enter details again.");
                i--;
            }
        }

        // Calculate BMI and determine weight status.
        for (int i = 0; i < number; i++) {

            // Convert height from cm to metres.
            double heightInMetres = height[i] / 100;

            // Calculate BMI.
            bmi[i] = weight[i] / (heightInMetres * heightInMetres);

            // Determine weight status.
            if (bmi[i] < 18.5) {
                status[i] = "Underweight";
            } else if (bmi[i] < 25) {
                status[i] = "Normal";
            } else if (bmi[i] < 30) {
                status[i] = "Overweight";
            } else {
                status[i] = "Obese";
            }
        }

        // Display details of each person.
        for (int i = 0; i < number; i++) {
            System.out.println("\nPerson " + (i + 1));
            System.out.println("Weight: " + weight[i] + " kg");
            System.out.println("Height: " + height[i] + " cm");
            System.out.println("BMI: " + bmi[i]);
            System.out.println("Status: " + status[i]);
        }

        // Close the Scanner.
        input.close();
    }
}
