
package javaArray.Level_2;

/*
 * Question 5 - Reverse a number using an array.
 * Input: A positive integer.
 * Output: Reversed number.
 * Hint => Store digits in an array and display them in reverse order.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class ReverseNumberArray {
    public static void main(String[] args) {

        // Create a Scanner object.
        Scanner input = new Scanner(System.in);

        // Get a positive number.
        System.out.print("Enter a positive number: ");
        int number = input.nextInt();

        // Validate the number.
        if (number < 0) {
            System.out.println("Invalid number.");
            input.close();
            return;
        }

        // Count the number of digits.
        int temp = number;
        int count = 0;

        // Zero contains one digit.
        if (temp == 0) {
            count = 1;
        } else {
            while (temp != 0) {
                count++;
                temp = temp / 10;
            }
        }

        // Create an array to store the digits.
        int[] digits = new int[count];

        // Store digits in the array.
        for (int i = 0; i < digits.length; i++) {
            digits[i] = number % 10;
            number = number / 10;
        }

        // Create an array to store digits in reverse order.
        int[] reverse = new int[count];

        // Copy the digits in reverse order.
        for (int i = 0; i < digits.length; i++) {
            reverse[i] = digits[digits.length - 1 - i];
        }

        // Display the reversed number.
        System.out.print("Reversed number: ");

        for (int i = 0; i < reverse.length; i++) {
            System.out.print(reverse[i]);
        }

        System.out.println();

        // Close the Scanner.
        input.close();
    }
}
