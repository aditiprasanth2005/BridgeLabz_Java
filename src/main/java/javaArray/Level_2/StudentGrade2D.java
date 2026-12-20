
package javaArray.Level_2;

/*
 * Question 9 - Calculate percentage and grade using a 2D array.
 * Input: Marks in Physics, Chemistry and Maths.
 * Output: Marks, percentage and grade of each student.
 * Hint => Store subject marks in a 2D array.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class StudentGrade2D {
    public static void main(String[] args) {

        // Create a Scanner object.
        Scanner input = new Scanner(System.in);

        // Get the number of students.
        System.out.print("Enter number of students: ");
        int number = input.nextInt();

        // Validate the number.
        if (number <= 0) {
            System.out.println("Invalid number.");
            input.close();
            return;
        }

        // Create a 2D array to store three subject marks.
        int[][] marks = new int[number][3];

        // Create arrays to store percentage and grade.
        double[] percentage = new double[number];
        String[] grade = new String[number];

        // Get marks of each student.
        for (int i = 0; i < number; i++) {

            System.out.println("\nStudent " + (i + 1));

            // Get Physics marks.
            System.out.print("Enter Physics marks: ");
            marks[i][0] = input.nextInt();

            // Get Chemistry marks.
            System.out.print("Enter Chemistry marks: ");
            marks[i][1] = input.nextInt();

            // Get Maths marks.
            System.out.print("Enter Maths marks: ");
            marks[i][2] = input.nextInt();

            // Validate all subject marks.
            if (marks[i][0] < 0 || marks[i][0] > 100 ||
                    marks[i][1] < 0 || marks[i][1] > 100 ||
                    marks[i][2] < 0 || marks[i][2] > 100) {

                System.out.println("Invalid marks. Enter again.");
                i--;
            }
        }

        // Calculate percentage and grade.
        for (int i = 0; i < number; i++) {

            // Calculate total marks.
            int total = marks[i][0] + marks[i][1] + marks[i][2];

            // Calculate percentage.
            percentage[i] = total / 3.0;

            // Assign grade based on percentage.
            if (percentage[i] >= 80) {
                grade[i] = "A";
            } else if (percentage[i] >= 70) {
                grade[i] = "B";
            } else if (percentage[i] >= 60) {
                grade[i] = "C";
            } else if (percentage[i] >= 50) {
                grade[i] = "D";
            } else if (percentage[i] >= 40) {
                grade[i] = "E";
            } else {
                grade[i] = "R";
            }
        }

        // Display student results.
        for (int i = 0; i < number; i++) {

            System.out.println("\nStudent " + (i + 1));
            System.out.println("Physics: " + marks[i][0]);
            System.out.println("Chemistry: " + marks[i][1]);
            System.out.println("Maths: " + marks[i][2]);
            System.out.println("Percentage: " + percentage[i] + "%");
            System.out.println("Grade: " + grade[i]);
        }

        // Close the Scanner.
        input.close();
    }
}
