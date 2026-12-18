
package javaProgrammingElement.Level_2;

/*
 * Question 3 - Write a program to take three double inputs
 * and calculate the results of four mathematical expressions.
 *
 * Input: Three double numbers a, b and c.
 * Output: Results of the four given expressions.
 * Hint => Use double data type and follow operator precedence.
 *
 * Author: Aditi Prasanth
 * Date: 18/12/2026
 */

import java.util.Scanner ;

public class DoubleOperation {
    public static void main(String[] args){

        // Create a Scanner object to accept user input.
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter the first number.
        System.out.println("Enter the first number :");

        // Store the first decimal number in variable a.
        double a = sc.nextDouble();

        // Ask the user to enter the second number.
        System.out.println("Enter the second number :");

        // Store the second decimal number in variable b.
        double b = sc.nextDouble();

        // Ask the user to enter the third number.
        System.out.println("Enter the third number :");

        // Store the third decimal number in variable c.
        double c = sc.nextDouble();

        // Calculate a + b * c using operator precedence.
        double expression1 = a + b * c;

        // Calculate a * b + c.
        double expression2 = a * b + c;

        // Calculate c + a / b using decimal division.
        double expression3 = c + a / b;

        // Calculate a % b + c using the modulus operator.
        double expression4 = a % b + c;

        // Display the result of the first expression.
        System.out.println("Result of a + b * c = " + expression1);

        // Display the result of the second expression.
        System.out.println("Result of a * b + c = " + expression2);

        // Display the result of the third expression.
        System.out.println("Result of c + a / b = " + expression3);

        // Display the result of the fourth expression.
        System.out.println("Result of a % b + c = " + expression4);

        // Close the Scanner object.
        sc.close();
    }
}