
package javaArray.Level_1;

/*
 * Question 8 - Find factors of a number and store them in an array.
 * Input: A positive integer.
 * Output: All factors of the number.
 * Hint => Increase the array size when it becomes full.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class FactorsArray {
    public static void main(String[] args) {

        // Create a Scanner object.
        Scanner input = new Scanner(System.in);

        // Get a positive number.
        System.out.print("Enter a positive number: ");
        int number = input.nextInt();

        // Validate the number.
        if (number <= 0) {
            System.out.println("Invalid number.");
            input.close();
            return;
        }

        // Create an array with an initial size of 10.
        int maxFactor = 10;
        int[] factors = new int[maxFactor];

        // Initialize the array index.
        int index = 0;

        // Find all factors of the number.
        for (int i = 1; i <= number; i++) {

            // Check whether i is a factor.
            if (number % i == 0) {

                // Increase array size if it is full.
                if (index == maxFactor) {

                    // Double the array size.
                    maxFactor = maxFactor * 2;

                    // Create a temporary array.
                    int[] temp = new int[maxFactor];

                    // Copy old elements into the new array.
                    for (int j = 0; j < factors.length; j++) {
                        temp[j] = factors[j];
                    }

                    // Assign the new array.
                    factors = temp;
                }

                // Store the factor.
                factors[index] = i;
                index++;
            }
        }

        // Display all factors.
        System.out.println("Factors of " + number + ":");

        for (int i = 0; i < index; i++) {
            System.out.print(factors[i] + " ");
        }

        // Close the Scanner.
        input.close();
    }
}
