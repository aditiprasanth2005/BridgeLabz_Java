
package javaControlFlow.Level_2;

/*
 * Question 3 - Calculate the average marks and grade
 * of a student in Physics, Chemistry and Maths.
 *
 * Input: Marks in Physics, Chemistry and Maths.
 * Output: Average percentage, grade and remarks.
 *
 * Hint => Calculate the average and use if-else-if
 * conditions to determine the grade.
 *
 * Author: Aditi Prasanth
 * Date: 20/12/2026
 */

import java.util.Scanner;

public class StudentGradeCalculator {
    public static void main(String[] args) {

        // Create a Scanner object to accept user input.
        Scanner sc = new Scanner(System.in);

        // Accept Physics marks.
        System.out.print("Physics marks: ");
        double physics = sc.nextDouble();

        // Accept Chemistry marks.
        System.out.print("Chemistry marks: ");
        double chemistry = sc.nextDouble();

        // Accept Maths marks.
        System.out.print("Maths marks: ");
        double maths = sc.nextDouble();

        // Calculate the average percentage of all three subjects.
        double average = (physics + chemistry + maths) / 3.0;

        // Declare variables to store the grade and remarks.
        char grade;
        String remarks;

        // Assign grade A for an average of 80% or above.
        if (average >= 80) {
            grade = 'A';
            remarks = "Level 4 - Above agency-normalized standards";

            // Assign grade B for an average of 70% or above.
        } else if (average >= 70) {
            grade = 'B';
            remarks = "Level 3 - At agency-normalized standards";

            // Assign grade C for an average of 60% or above.
        } else if (average >= 60) {
            grade = 'C';
            remarks = "Level 2 - Approaching agency-normalized standards";

            // Assign grade D for an average of 50% or above.
        } else if (average >= 50) {
            grade = 'D';
            remarks = "Level 1 - Well below agency-normalized standards";

            // Assign grade E for an average of 40% or above.
        } else if (average >= 40) {
            grade = 'E';
            remarks = "Level 1- - Too below agency-normalized standards";

            // Assign grade R for an average below 40%.
        } else {
            grade = 'R';
            remarks = "Remedial standards";
        }

        // Display the average percentage.
        System.out.println("Average: " + average + "%");

        // Display the assigned grade.
        System.out.println("Grade: " + grade);

        // Display the corresponding remarks.
        System.out.println("Remarks: " + remarks);

        // Close the Scanner object.
        sc.close();
    }
}
