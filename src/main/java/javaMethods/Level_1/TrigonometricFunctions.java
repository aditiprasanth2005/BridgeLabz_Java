
package javaMethods.Level_1;

/*
 * Question 12 - Calculate trigonometric functions using Math class.
 * Input: Angle in degrees.
 * Output: Sine, cosine and tangent.
 * Hint => Convert degrees into radians before using Math functions.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class TrigonometricFunctions {

    // Method to calculate sine, cosine and tangent.
    public static double[] calculateTrigonometricFunctions(double angle) {

        // Convert degrees into radians.
        double radians = Math.toRadians(angle);

        // Calculate sine.
        double sine = Math.sin(radians);

        // Calculate cosine.
        double cosine = Math.cos(radians);

        // Calculate tangent.
        double tangent = Math.tan(radians);

        // Store results in an array.
        double[] result = {sine, cosine, tangent};

        // Return the array.
        return result;
    }

    public static void main(String[] args) {

        // Create a Scanner object.
        Scanner input = new Scanner(System.in);

        // Get angle in degrees.
        System.out.print("Enter angle in degrees: ");
        double angle = input.nextDouble();

        // Call the method.
        double[] result = calculateTrigonometricFunctions(angle);

        // Display the results.
        System.out.println("Sine: " + result[0]);
        System.out.println("Cosine: " + result[1]);
        System.out.println("Tangent: " + result[2]);

        // Close the Scanner.
        input.close();
    }
}
