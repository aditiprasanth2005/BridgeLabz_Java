
package javaMethods.Level_1;

/*
 * Question 4 - Calculate rounds required to complete 5 km.
 * Input: Three sides of a triangular park.
 * Output: Number of rounds required.
 * Hint => Rounds = Total distance / Perimeter.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class TriangularPark {

    // Method to calculate the number of rounds.
    public static double calculateRounds(double side1, double side2, double side3) {

        // Calculate the perimeter.
        double perimeter = side1 + side2 + side3;

        // Calculate rounds required for 5000 metres.
        double rounds = 5000 / perimeter;

        // Return the result.
        return rounds;
    }

    public static void main(String[] args) {

        // Create a Scanner object.
        Scanner input = new Scanner(System.in);

        // Get the three sides.
        System.out.print("Enter first side: ");
        double side1 = input.nextDouble();

        System.out.print("Enter second side: ");
        double side2 = input.nextDouble();

        System.out.print("Enter third side: ");
        double side3 = input.nextDouble();

        // Validate the sides.
        if (side1 <= 0 || side2 <= 0 || side3 <= 0) {
            System.out.println("Invalid side length.");
        } else {

            // Call the method.
            double rounds = calculateRounds(side1, side2, side3);

            // Display the result.
            System.out.println("Number of rounds required: " + rounds);
        }

        // Close the Scanner.
        input.close();
    }
}
