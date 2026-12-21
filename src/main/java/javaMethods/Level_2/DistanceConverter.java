package javaMethods.Level_2;

/*
 * Question 4 - Convert distance units.
 * Input: Distance values.
 * Output: Converted distance values.
 * Hint => Use static methods for all conversions.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class DistanceConverter {

    public static double convertKmToMiles(double km) {
        return km * 0.621371;
    }

    public static double convertMilesToKm(double miles) {
        return miles * 1.60934;
    }

    public static double convertMetersToFeet(double meters) {
        return meters * 3.28084;
    }

    public static double convertFeetToMeters(double feet) {
        return feet * 0.3048;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter kilometres: ");
        double km = input.nextDouble();

        System.out.print("Enter miles: ");
        double miles = input.nextDouble();

        System.out.print("Enter metres: ");
        double meters = input.nextDouble();

        System.out.print("Enter feet: ");
        double feet = input.nextDouble();

        System.out.println("Kilometres to miles: " + convertKmToMiles(km));
        System.out.println("Miles to kilometres: " + convertMilesToKm(miles));
        System.out.println("Metres to feet: " + convertMetersToFeet(meters));
        System.out.println("Feet to metres: " + convertFeetToMeters(feet));

        input.close();
    }
}