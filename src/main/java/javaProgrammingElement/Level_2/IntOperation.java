
package javaProgrammingElement.Level_2;

/*
 * Question 2 - Write a program to take three integer inputs
 * and calculate the results of four mathematical expressions.
 *
 * Input: Three integer numbers a, b and c.
 * Output: Results of the four given expressions.
 * Hint => Follow operator precedence while evaluating expressions.
 *
 * Author: Aditi Prasanth
 * Date: 18/12/2026
 */

import java.util.Scanner ;

public class IntOperation {
    public static void main(String[] args){

        // Create a Scanner object to accept user input.
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter the first number.
        System.out.println("Enter the first number :");

        // Store the first integer in variable a.
        int a = sc.nextInt();

        // Ask the user to enter the second number.
        System.out.println("Enter the second number :");

        // Store the second integer in variable b.
        int b = sc.nextInt();

        // Ask the user to enter the third number.
        System.out.println("Enter the third number :");

        // Store the third integer in variable c.
        int c = sc.nextInt();

        // Calculate a + b * c using operator precedence.
        int expression1 = a + b * c;

        // Calculate a * b + c.
        int expression2 = a * b + c;

        // Calculate c + a / b using integer division.
        int expression3 = c + a / b;

        // Calculate a % b + c using the modulus operator.
        int expression4 = a % b + c;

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