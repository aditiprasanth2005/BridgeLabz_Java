
package javaMethods.Level_1;

/*
 * Question 11 - Calculate wind chill temperature.
 * Input: Temperature and wind speed.
 * Output: Wind chill temperature.
 * Hint => Use the wind chill formula in a separate method.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class WindChill {

    // Method to calculate wind chill temperature.
    public static double calculateWindChill(double temperature, double windSpeed) {

        // Calculate wind speed raised to the power 0.16.
        double windFactor = Math.pow(windSpeed, 0.16);

        // Apply the wind chill formula.
        double windChill = 35.74 + (0.6215 * temperature)
                + ((0.4275 * temperature - 35.75) * windFactor);

        // Return the wind chill temperature.
        return windChill;
    }

    public static void main(String[] args) {

        // Create a Scanner object.
        Scanner input = new Scanner(System.in);

        // Get temperature.
        System.out.print("Enter temperature in Fahrenheit: ");
        double temperature = input.nextDouble();

        // Get wind speed.
        System.out.print("Enter wind speed in mph: ");
        double windSpeed = input.nextDouble();

        // Validate wind speed.
        if (windSpeed <= 0) {
            System.out.println("Invalid wind speed.");
        } else {

            // Call the method.
            double result = calculateWindChill(temperature, windSpeed);

            // Display the result.
            System.out.println("Wind chill temperature: " + result);
        }

        // Close the Scanner.
        input.close();
    }
}
