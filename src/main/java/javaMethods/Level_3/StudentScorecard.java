package javaMethods.Level_3;

import java.util.Scanner;

/*
 * Question 12 - Student Scorecard
 * Input: Number of students
 * Output: Physics, Chemistry, Maths marks, total, average and percentage
 * Hint => Generate random 2-digit PCM scores and store them in a 2D array.
 *         Use Math.round() to round results to 2 decimal places.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class StudentScorecard {

    // Method to generate random two-digit PCM scores
    static int[][] generateScores(int students) {

        int[][] scores = new int[students][3];

        for (int i = 0; i < students; i++) {
            for (int j = 0; j < 3; j++) {
                scores[i][j] = (int) (Math.random() * 90) + 10;
            }
        }

        return scores;
    }

    // Method to calculate total, average and percentage for each student
    static double[][] calculateResults(int[][] scores) {

        double[][] results = new double[scores.length][3];

        for (int i = 0; i < scores.length; i++) {

            int total = scores[i][0] + scores[i][1] + scores[i][2];

            double average = total / 3.0;
            double percentage = (total / 300.0) * 100;

            results[i][0] = Math.round(total * 100.0) / 100.0;
            results[i][1] = Math.round(average * 100.0) / 100.0;
            results[i][2] = Math.round(percentage * 100.0) / 100.0;
        }

        return results;
    }

    // Method to display the complete student scorecard
    static void displayScorecard(int[][] scores, double[][] results) {

        System.out.println("\nStudent\tPhysics\tChemistry\tMaths\tTotal\tAverage\tPercentage");

        for (int i = 0; i < scores.length; i++) {

            System.out.println((i + 1) + "\t" + scores[i][0] + "\t"
                    + scores[i][1] + "\t\t" + scores[i][2] + "\t"
                    + results[i][0] + "\t" + results[i][1] + "\t"
                    + results[i][2] + "%");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int students = sc.nextInt();

        if (students <= 0) {
            System.out.println("Invalid number of students.");
            sc.close();
            return;
        }

        int[][] scores = generateScores(students);

        double[][] results = calculateResults(scores);

        // Display the generated scores and calculated results
        displayScorecard(scores, results);

        sc.close();
    }
}