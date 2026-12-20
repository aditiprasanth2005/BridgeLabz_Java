
package javaMethods.Level_1;

/*
 * Question 2 - Find maximum handshakes among students.
 * Input: Number of students.
 * Output: Maximum possible handshakes.
 * Hint => Use the combination formula n * (n - 1) / 2.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class MaximumHandshakes {

    // Method to calculate maximum handshakes.
    public static int calculateHandshakes(int numberOfStudents) {

        // Calculate the number of handshakes.
        int handshakes = (numberOfStudents * (numberOfStudents - 1)) / 2;

        // Return the result.
        return handshakes;
    }

    public static void main(String[] args) {

        // Create a Scanner object.
        Scanner input = new Scanner(System.in);

        // Get the number of students.
        System.out.print("Enter number of students: ");
        int numberOfStudents = input.nextInt();

        // Validate input.
        if (numberOfStudents < 0) {
            System.out.println("Invalid number of students.");
        } else {

            // Call the method.
            int result = calculateHandshakes(numberOfStudents);

            // Display the result.
            System.out.println("Maximum handshakes: " + result);
        }

        // Close the Scanner.
        input.close();
    }
}
