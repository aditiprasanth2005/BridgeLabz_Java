package javaString.Level_2;

/*
 * Question 8 - Student Voting Eligibility
 * Input: Number of students
 * Output: Age and voting eligibility of each student
 * Hint => Generate random 2-digit ages and store age and eligibility
 *         in a 2D String array. Age must be at least 18 to vote.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class StudentVotingTable {

    // Method to generate random two-digit ages for students
    static int[] generateAges(int numberOfStudents) {

        int[] ages = new int[numberOfStudents];

        for (int i = 0; i < numberOfStudents; i++) {
            ages[i] = (int) (Math.random() * 90) + 10;
        }

        return ages;
    }

    // Method to determine voting eligibility
    static String[][] checkVotingEligibility(int[] ages) {

        String[][] result = new String[ages.length][2];

        for (int i = 0; i < ages.length; i++) {

            result[i][0] = String.valueOf(ages[i]);

            if (ages[i] < 0) {
                result[i][1] = "Cannot Vote";
            } else if (ages[i] >= 18) {
                result[i][1] = "Can Vote";
            } else {
                result[i][1] = "Cannot Vote";
            }
        }

        return result;
    }

    // Method to display student ages and voting eligibility
    static void displayTable(String[][] result) {

        System.out.println("\nStudent\tAge\tEligibility");

        for (int i = 0; i < result.length; i++) {
            System.out.println((i + 1) + "\t" + result[i][0]
                    + "\t" + result[i][1]);
        }
    }

    public static void main(String[] args) {

        int numberOfStudents = 10;

        int[] ages = generateAges(numberOfStudents);

        String[][] result = checkVotingEligibility(ages);

        // Display the voting eligibility report
        displayTable(result);
    }
}