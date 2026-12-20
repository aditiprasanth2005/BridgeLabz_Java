
package javaArray.Level_2;

/*
 * Question 7 - Calculate BMI using a two-dimensional array.
 * Input: Number of people, weight and height.
 * Output: Height, weight, BMI and weight status.
 * Hint => Store weight, height and BMI in a 2D array.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class BMICalculator2D {
    public static void main(String[] args) {

        // Create a Scanner object.
        Scanner input = new Scanner(System.in);

        // Get the number of people.
        System.out.print("Enter number of people: ");
        int number = input.nextInt();

        // Validate the number.
        if (number <= 0) {
            System.out.println("Invalid number.");
            input.close();
            return;
        }

        // Create a 2D array to store weight, height and BMI.
        double[][] personData = new double[number][3];

        // Create an array to store weight status.
        String[] weightStatus = new String[number];

        // Get weight and height of each person.
        for (int i = 0; i < number; i++) {

            // Get weight.
            System.out.print("Enter weight in kg for person " + (i + 1) + ": ");
            personData[i][0] = input.nextDouble();

            // Get height.
            System.out.print("Enter height in cm for person " + (i + 1) + ": ");
            personData[i][1] = input.nextDouble();

            // Repeat input if values are invalid.
            if (personData[i][0] <= 0 || personData[i][1] <= 0) {
                System.out.println("Invalid input. Enter details again.");
                i--;
            }
        }

        // Calculate BMI and weight status.
        for (int i = 0; i < number; i++) {

            // Convert height from cm to metres.
            double heightInMetres = personData[i][1] / 100;

            // Calculate and store BMI in the third column.
            personData[i][2] = personData[i][0] /
                    (heightInMetres * heightInMetres);

            // Determine weight status.
            if (personData[i][2] < 18.5) {
                weightStatus[i] = "Underweight";
            } else if (personData[i][2] < 25) {
                weightStatus[i] = "Normal";
            } else if (personData[i][2] < 30) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }

        // Display the details of each person.
        for (int i = 0; i < number; i++) {
            System.out.println("\nPerson " + (i + 1));
            System.out.println("Weight: " + personData[i][0] + " kg");
            System.out.println("Height: " + personData[i][1] + " cm");
            System.out.println("BMI: " + personData[i][2]);
            System.out.println("Status: " + weightStatus[i]);
        }

        // Close the Scanner.
        input.close();
    }
}
