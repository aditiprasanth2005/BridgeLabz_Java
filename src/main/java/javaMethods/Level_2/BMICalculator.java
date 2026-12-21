package javaMethods.Level_2;

import java.util.Scanner;

/*
 * Question 10 - BMI Calculator
 * Input: Weight and height of 10 people
 * Output: BMI and BMI category of each person
 * Hint => Use a 2D array to store weight, height and BMI.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class BMICalculator {

    // Method to calculate BMI
    static double calculateBMI(double weight, double heightCm) {

        double heightMetres = heightCm / 100;

        return weight / (heightMetres * heightMetres);
    }

    // Method to determine BMI category
    static String getBMIStatus(double bmi) {

        if (bmi < 18.5) {
            return "Underweight";
        } else if (bmi < 25) {
            return "Normal";
        } else if (bmi < 30) {
            return "Overweight";
        } else {
            return "Obese";
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Store weight, height and BMI
        double[][] people = new double[10][3];

        String[] status = new String[10];

        // Accept weight and height
        for (int i = 0; i < 10; i++) {

            System.out.println("Person " + (i + 1));

            System.out.print("Enter weight in kg: ");
            people[i][0] = sc.nextDouble();

            System.out.print("Enter height in cm: ");
            people[i][1] = sc.nextDouble();

            // Calculate BMI and store it
            people[i][2] = calculateBMI(people[i][0], people[i][1]);

            // Determine BMI category
            status[i] = getBMIStatus(people[i][2]);
        }

        // Display results
        System.out.println("\nBMI REPORT");

        for (int i = 0; i < 10; i++) {

            System.out.println("Person " + (i + 1));
            System.out.println("Weight: " + people[i][0]);
            System.out.println("Height: " + people[i][1]);
            System.out.println("BMI: " + people[i][2]);
            System.out.println("Status: " + status[i]);
        }

        sc.close();
    }
}