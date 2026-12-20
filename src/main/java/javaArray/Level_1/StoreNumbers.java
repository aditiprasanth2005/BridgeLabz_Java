
package javaArray.Level_1;

/*
 * Question 4 - Store up to 10 positive numbers and calculate their sum.
 * Input: Positive double values.
 * Output: Stored numbers and their sum.
 * Hint => Stop when the user enters zero, a negative number or 10 values.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class StoreNumbers {
    public static void main(String[] args) {

        // Create a Scanner object.
        Scanner input = new Scanner(System.in);

        // Create an array to store 10 numbers.
        double[] numbers = new double[10];

        // Initialize the index.
        int index = 0;

        // Take input until the array is full or an invalid number is entered.
        while (true) {

            // Stop if all 10 positions are filled.
            if (index == numbers.length) {
                break;
            }

            // Get a number from the user.
            System.out.print("Enter a positive number: ");
            double number = input.nextDouble();

            // Stop if the number is zero or negative.
            if (number <= 0) {
                break;
            }

            // Store the number in the array.
            numbers[index] = number;

            // Move to the next array position.
            index++;
        }

        // Initialize the total.
        double total = 0.0;

        // Display stored numbers and calculate their sum.
        System.out.println("Stored numbers:");

        for (int i = 0; i < index; i++) {
            System.out.println(numbers[i]);
            total = total + numbers[i];
        }

        // Display the total.
        System.out.println("Sum: " + total);

        // Close the Scanner.
        input.close();
    }
}
