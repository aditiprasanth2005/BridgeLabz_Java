
package javaArray.Level_1;

/*
 * Question 1 - Check voting eligibility of 10 students.
 * Input: Ages of 10 students.
 * Output: Whether each student can vote.
 * Hint => Store ages in an array and check each age.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class VotingEligibility {
    public static void main(String[] args) {

        // Create a Scanner object.
        Scanner input = new Scanner(System.in);

        // Create an array to store ages of 10 students.
        int[] ages = new int[10];

        // Get the ages from the user.
        for (int i = 0; i < ages.length; i++) {
            System.out.print("Enter age of student " + (i + 1) + ": ");
            ages[i] = input.nextInt();
        }

        // Check voting eligibility of each student.
        for (int i = 0; i < ages.length; i++) {

            if (ages[i] < 0) {
                System.out.println("Invalid age: " + ages[i]);
            } else if (ages[i] >= 18) {
                System.out.println("Student with age " + ages[i] + " can vote.");
            } else {
                System.out.println("Student with age " + ages[i] + " cannot vote.");
            }
        }

        // Close the Scanner.
        input.close();
    }
}
