
package javaMethods.Level_1;

/*
 * Question 3 - Find maximum handshakes among students.
 * Input: Number of students.
 * Output: Maximum possible handshakes.
 * Hint => Use the combination formula directly.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class MaximumHandshakesWithoutMethod {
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

            // Calculate maximum handshakes directly.
            int handshakes = (numberOfStudents * (numberOfStudents - 1)) / 2;

            // Display the result.
            System.out.println("Maximum handshakes: " + handshakes);
        }

        // Close the Scanner.
        input.close();
    }
}
