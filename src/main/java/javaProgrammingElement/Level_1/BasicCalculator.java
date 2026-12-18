package javaProgrammingElement.Level_1;
/*Question 11 - Create a basic calculator that performs
 * addition, subtraction, multiplication and division.
- Input: Two numbers
- Output: Results of all four arithmetic operations.
 * Hint:addition = number1 + number2
        subtraction = number1 - number2
        multiplication = number1 * number2
        division = number1 / number2
 * Author: Aditi Prasanth
 * Date: 18/12/2026
 */

import java.util.Scanner;

public class BasicCalculator {
    public static void main(String[] args) {
        // create scanner object
        Scanner sc = new Scanner(System.in);
        // get first number
        System.out.println("Enter the first number: ");
        double number1 = sc.nextDouble();
        // get second number
        System.out.println("Enter the second number: ");
        double number2 = sc.nextDouble();
        // calculate addition
        double addition = number1 + number2;
        // calculate subtraction
        double subtraction = number1 - number2;
        // calculate multiplication
        double multiplication = number1 * number2;
        // calculate division
        double division = number1 / number2;
        // display results
        System.out.println("Addition: " + addition);
        System.out.println("Subtraction: " + subtraction);
        System.out.println("Multiplication: " + multiplication);
        System.out.println("Division: " + division);
        sc.close();
    }
}

