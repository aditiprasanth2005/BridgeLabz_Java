package javaMethods.Level_3;

import java.util.Scanner;

/*
 * Question 12 - Student PCM Scorecard
 * Input: Number of students
 * Output: Subject scores, total, average and percentage
 * Hint => Use 2D arrays and Math.round().
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class StudentScorecard {

    static int[][] generateScores(int students) {

        int[][] scores = new int[students][3];

        for (int i = 0; i < students; i++) {

            // Generate two-digit marks
            for (int j = 0; j < 3; j++) {
                scores[i][j] = (int) (Math.random() * 100);
            }
        }

        return scores;
    }

    static double[][] calculateResults(int[][] scores) {

        double[][] results = new double[scores.length][3];

        for (int i = 0; i < scores.length; i++) {

            int total = scores[i][0] + scores[i][1] + scores[i][2];

            double average = total / 3.0;

            double percentage = (total / 300.0) * 100;

            results[i][0] = total;
            results[i][1] = Math.round(average * 100.0) / 100.0;
            results[i][2] = Math.round(percentage * 100.0) / 100.0;
        }

        return results;
    }

    static void displayScorecard(int[][] scores, double[][] results) {

        System.out.println("Student\tPhysics\tChemistry\tMaths\tTotal\tAverage\tPercentage");

        for (int i = 0; i < scores.length; i++) {

            System.out.println(
                    (i + 1) + "\t" +
                            scores[i][0] + "\t" +
                            scores[i][1] + "\t\t" +
                            scores[i][2] + "\t" +
                            results[i][0] + "\t" +
                            results[i][1] + "\t" +
                            results[i][2]
            );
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

        displayScorecard(scores, results);

        sc.close();
    }
}