package javaMethods.Level_2;

/*
 * Question 5 - Convert yards, feet, metres and inches.
 * Input: Distance values.
 * Output: Converted distance values.
 * Hint => Create static methods for each conversion.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class LengthConverter {

    public static double convertYardsToFeet(double yards) {
        return yards * 3;
    }

    public static double convertFeetToYards(double feet) {
        return feet * 0.333333;
    }

    public static double convertMetersToInches(double meters) {
        return meters * 39.3701;
    }

    public static double convertInchesToMeters(double inches) {
        return inches * 0.0254;
    }

    public static double convertInchesToCm(double inches) {
        return inches * 2.54;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter yards: ");
        double yards = input.nextDouble();

        System.out.print("Enter feet: ");
        double feet = input.nextDouble();

        System.out.print("Enter metres: ");
        double meters = input.nextDouble();

        System.out.print("Enter inches: ");
        double inches = input.nextDouble();

        System.out.println("Yards to feet: " + convertYardsToFeet(yards));
        System.out.println("Feet to yards: " + convertFeetToYards(feet));
        System.out.println("Metres to inches: " + convertMetersToInches(meters));
        System.out.println("Inches to metres: " + convertInchesToMeters(inches));
        System.out.println("Inches to cm: " + convertInchesToCm(inches));

        input.close();
    }
}