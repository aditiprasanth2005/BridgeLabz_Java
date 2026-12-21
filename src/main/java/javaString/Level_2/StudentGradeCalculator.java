package javaString.Level_2;

import java.util.Scanner;

/*
 * Question 10 - Student Grade Calculator
 * Input: Number of students
 * Output: PCM marks, total, average, percentage and grade
 * Hint => Generate random 2-digit PCM scores, calculate results,
 *         round values to 2 decimal places and assign grades.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class StudentGradeCalculator {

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

    // Method to calculate total, average and percentage
    static double[][] calculateResults(int[][] scores) {

        double[][] results = new double[scores.length][3];

        for (int i = 0; i < scores.length; i++) {

            double total = scores[i][0] + scores[i][1] + scores[i][2];
            double average = total / 3.0;
            double percentage = (total / 300.0) * 100;

            results[i][0] = Math.round(total * 100.0) / 100.0;
            results[i][1] = Math.round(average * 100.0) / 100.0;
            results[i][2] = Math.round(percentage * 100.0) / 100.0;
        }

        return results;
    }

    // Method to calculate grades based on percentage
    static String[][] calculateGrades(double[][] results) {

        String[][] grades = new String[results.length][1];

        for (int i = 0; i < results.length; i++) {

            double percentage = results[i][2];

            if (percentage >= 80) {
                grades[i][0] = "A";
            } else if (percentage >= 70) {
                grades[i][0] = "B";
            } else if (percentage >= 60) {
                grades[i][0] = "C";
            } else if (percentage >= 50) {
                grades[i][0] = "D";
            } else if (percentage >= 40) {
                grades[i][0] = "E";
            } else {
                grades[i][0] = "R";
            }
        }

        return grades;
    }

    // Method to display the complete student scorecard
    static void displayScorecard(int[][] scores, double[][] results,
                                 String[][] grades) {

        System.out.println("\nStudent\tPhysics\tChemistry\tMaths\tTotal\tAverage\tPercentage\tGrade");

        for (int i = 0; i < scores.length; i++) {

            System.out.println((i + 1) + "\t" + scores[i][0] + "\t"
                    + scores[i][1] + "\t\t" + scores[i][2] + "\t"
                    + results[i][0] + "\t" + results[i][1] + "\t"
                    + results[i][2] + "%\t\t" + grades[i][0]);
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

        String[][] grades = calculateGrades(results);

        // Display scores, calculated results and grades
        displayScorecard(scores, results, grades);

        sc.close();
    }
}