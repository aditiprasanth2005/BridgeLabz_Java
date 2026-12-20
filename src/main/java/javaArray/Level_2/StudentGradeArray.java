
package javaArray.Level_2;

/*
 * Question 8 - Calculate percentage and grade of students using arrays.
 * Input: Marks in Physics, Chemistry and Maths.
 * Output: Marks, percentage and grade of each student.
 * Hint => Use arrays to store marks, percentages and grades.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class StudentGradeArray {
    public static void main(String[] args) {

        // Create a Scanner object.
        Scanner input = new Scanner(System.in);

        // Get the number of students.
        System.out.print("Enter number of students: ");
        int number = input.nextInt();

        // Validate the number of students.
        if (number <= 0) {
            System.out.println("Invalid number.");
            input.close();
            return;
        }

        // Create arrays to store subject marks.
        int[] physics = new int[number];
        int[] chemistry = new int[number];
        int[] maths = new int[number];

        // Create arrays to store percentage and grade.
        double[] percentage = new double[number];
        String[] grade = new String[number];

        // Get marks of each student.
        for (int i = 0; i < number; i++) {

            System.out.println("\nStudent " + (i + 1));

            // Get Physics marks.
            System.out.print("Enter Physics marks: ");
            physics[i] = input.nextInt();

            // Get Chemistry marks.
            System.out.print("Enter Chemistry marks: ");
            chemistry[i] = input.nextInt();

            // Get Maths marks.
            System.out.print("Enter Maths marks: ");
            maths[i] = input.nextInt();

            // Validate marks.
            if (physics[i] < 0 || physics[i] > 100 ||
                    chemistry[i] < 0 || chemistry[i] > 100 ||
                    maths[i] < 0 || maths[i] > 100) {

                System.out.println("Invalid marks. Enter again.");
                i--;
            }
        }

        // Calculate percentage and grade.
        for (int i = 0; i < number; i++) {

            // Calculate total marks and percentage.
            int total = physics[i] + chemistry[i] + maths[i];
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
            System.out.println("Physics: " + physics[i]);
            System.out.println("Chemistry: " + chemistry[i]);
            System.out.println("Maths: " + maths[i]);
            System.out.println("Percentage: " + percentage[i] + "%");
            System.out.println("Grade: " + grade[i]);
        }

        // Close the Scanner.
        input.close();
    }
}
