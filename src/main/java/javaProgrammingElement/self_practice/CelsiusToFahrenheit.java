package javaProgrammingElement.self_practice;

import java.util.Scanner;

public class CelsiusToFahrenheit {
    public static void main(String[] args) {

        // Create a Scanner object to accept user input.
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter the temperature in Celsius
        System.out.println("Enter the temperature in Celsius :");

        // Store the temperature in celsius
        double celsius = sc.nextDouble();

        double fahrenheit = (celsius *(9.0/5.0)) + 32;
        System.out.println("Temperature in Fahrenheit :" + fahrenheit);
    }
}