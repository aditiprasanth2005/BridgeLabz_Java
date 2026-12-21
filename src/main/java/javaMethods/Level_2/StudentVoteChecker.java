package javaMethods.Level_2;

import java.util.Scanner;

/*
 * Question 7 - Student Voting Eligibility
 * Input: Ages of 10 students
 * Output: Whether each student can vote
 * Hint => Create a boolean method to check voting eligibility.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class StudentVoteChecker {

    // Method to check whether a student can vote
    static boolean canStudentVote(int age) {

        if (age < 0) {
            return false;
        }

        return age >= 18;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] ages = new int[10];

        // Accept ages of 10 students
        for (int i = 0; i < 10; i++) {
            System.out.print("Enter age of student " + (i + 1) + ": ");
            ages[i] = sc.nextInt();
        }

        // Check voting eligibility
        for (int i = 0; i < 10; i++) {

            if (canStudentVote(ages[i])) {
                System.out.println("Student " + (i + 1) + " can vote.");
            } else {
                System.out.println("Student " + (i + 1) + " cannot vote.");
            }
        }

        sc.close();
    }
}