
package javaProgrammingElement.Level_2;

/*
 * Question 7 - Write a program to swap two numbers.
 *
 * Input: Two integer numbers A and B.
 * Output: Values of A and B before and after swapping.
 * Hint => Use a temporary variable to swap the values.
 *
 * Author: Aditi Prasanth
 * Date: 18/12/2026
 */

import java.util.Scanner;

public class SwapNumbers {
    public static void main(String[] args){

        // Create a Scanner object to accept user input.
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter the first number.
        System.out.println("Enter the first number (A) :");

        // Store the first integer in variable a.
        int a = sc.nextInt();

        // Ask the user to enter the second number.
        System.out.println("Enter the second number (B) :");

        // Store the second integer in variable b.
        int b = sc.nextInt();

        // Display the value of A before swapping.
        System.out.println("A before swapping : " + a);

        // Display the value of B before swapping.
        System.out.println("B before swapping : " + b);

        // Declare a temporary variable to hold a value during swapping.
        int temp;

        // Store the value of a in temp.
        temp = a;

        // Assign the value of b to a.
        a = b ;

        // Assign the original value of a from temp to b.
        b = temp;

        // Display the value of A after swapping.
        System.out.println("A after swapping : " + a);

        // Display the value of B after swapping.
        System.out.println("B after swapping : " + b);
    }
}
