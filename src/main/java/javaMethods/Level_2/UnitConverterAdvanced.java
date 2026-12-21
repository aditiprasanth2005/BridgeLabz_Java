package javaMethods.Level_2;

import java.util.Scanner;

/*
 * Question 6 - Unit Converter
 * Input: Temperature, weight and volume values
 * Output: Converted values
 * Hint => Use static methods for each conversion.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class UnitConverterAdvanced {

    // Fahrenheit to Celsius
    static double fahrenheitToCelsius(double fahrenheit) {
        return (fahrenheit - 32) * 5 / 9;
    }

    // Celsius to Fahrenheit
    static double celsiusToFahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32;
    }

    // Pounds to kilograms
    static double poundsToKg(double pounds) {
        return pounds * 0.453592;
    }

    // Kilograms to pounds
    static double kgToPounds(double kg) {
        return kg * 2.20462;
    }

    // Gallons to litres
    static double gallonsToLitres(double gallons) {
        return gallons * 3.78541;
    }

    // Litres to gallons
    static double litresToGallons(double litres) {
        return litres * 0.264172;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Fahrenheit: ");
        double fahrenheit = sc.nextDouble();

        System.out.print("Enter Celsius: ");
        double celsius = sc.nextDouble();

        System.out.print("Enter Pounds: ");
        double pounds = sc.nextDouble();

        System.out.print("Enter Kilograms: ");
        double kg = sc.nextDouble();

        System.out.print("Enter Gallons: ");
        double gallons = sc.nextDouble();

        System.out.print("Enter Litres: ");
        double litres = sc.nextDouble();

        // Display converted values
        System.out.println("Celsius: " + fahrenheitToCelsius(fahrenheit));
        System.out.println("Fahrenheit: " + celsiusToFahrenheit(celsius));
        System.out.println("Kilograms: " + poundsToKg(pounds));
        System.out.println("Pounds: " + kgToPounds(kg));
        System.out.println("Litres: " + gallonsToLitres(gallons));
        System.out.println("Gallons: " + litresToGallons(litres));

        sc.close();
    }
}