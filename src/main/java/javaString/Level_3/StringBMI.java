package javaString.Level_3;

import java.util.Scanner;

/*
 * Question 1 - BMI Calculator
 * Input: Weight and height of 10 people
 * Output: Height, weight, BMI and BMI category of each person
 * Hint => Store weight and height in a 2D array, calculate BMI and
 *         status, and display the results in a tabular format.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class StringBMI {

    // Method to calculate BMI using weight and height
    static double calculateBMI(double weight, double heightCm) {

        double heightMetres = heightCm / 100;

        return weight / (heightMetres * heightMetres);
    }

    // Method to determine the BMI category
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

    // Method to calculate BMI and status for all 10 people
    static String[][] calculateResults(double[][] people) {

        String[][] results = new String[10][4];

        for (int i = 0; i < 10; i++) {

            double weight = people[i][0];
            double height = people[i][1];

            double bmi = calculateBMI(weight, height);
            String status = getBMIStatus(bmi);

            results[i][0] = String.valueOf(height);
            results[i][1] = String.valueOf(weight);
            results[i][2] = String.format("%.2f", bmi);
            results[i][3] = status;
        }

        return results;
    }

    // Method to display the BMI report
    static void displayResults(String[][] results) {

        System.out.println("\nPerson\tHeight\tWeight\tBMI\tStatus");

        for (int i = 0; i < results.length; i++) {
            System.out.println((i + 1) + "\t" + results[i][0] + "\t"
                    + results[i][1] + "\t" + results[i][2] + "\t"
                    + results[i][3]);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double[][] people = new double[10][2];

        // Accept weight and height for all 10 people
        for (int i = 0; i < 10; i++) {

            System.out.println("\nPerson " + (i + 1));

            System.out.print("Enter weight in kg: ");
            people[i][0] = sc.nextDouble();

            System.out.print("Enter height in cm: ");
            people[i][1] = sc.nextDouble();
        }

        // Calculate BMI results and display the report
        String[][] results = calculateResults(people);

        displayResults(results);

        sc.close();
    }
}