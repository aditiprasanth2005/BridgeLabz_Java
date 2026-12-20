
package javaControlFlow.Level_3;

/*
 * Question 6 - Create a calculator using switch-case.
 * Input: Two double numbers and an arithmetic operator.
 * Output: Result of the selected arithmetic operation.
 * Hint => Use switch-case for +, -, * and /.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class CalculatorSwitch {
    public static void main(String[] args) {

        // Create a Scanner object.
        Scanner input = new Scanner(System.in);

        // Get the first number.
        System.out.print("Enter the first number: ");
        double first = input.nextDouble();

        // Get the second number.
        System.out.print("Enter the second number: ");
        double second = input.nextDouble();

        // Get the arithmetic operator.
        System.out.print("Enter an operator (+, -, *, /): ");
        String op = input.next();

        // Perform the operation based on the selected operator.
        switch (op) {

            case "+":
                // Add the two numbers.
                System.out.println("Result: " + (first + second));
                break;

            case "-":
                // Subtract the second number from the first.
                System.out.println("Result: " + (first - second));
                break;

            case "*":
                // Multiply the two numbers.
                System.out.println("Result: " + (first * second));
                break;

            case "/":
                // Check whether the divisor is zero.
                if (second == 0) {
                    System.out.println("Cannot divide by zero.");
                } else {

                    // Divide the first number by the second.
                    System.out.println("Result: " + (first / second));
                }
                break;

            default:
                // Handle an invalid operator.
                System.out.println("Invalid Operator.");
        }

        // Close the Scanner object.
        input.close();
    }
}
