
package javaArray.Level_2;

/*
 * Question 4 - Find largest and second largest digits using a dynamic array.
 * Input: A positive integer.
 * Output: Largest and second largest digits.
 * Hint => Increase array size by 10 when it becomes full.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class DynamicLargestSecondLargest {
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
        int maxDigit = 10;
        int[] digits = new int[maxDigit];

        // Initialize the index.
        int index = 0;

        // Store all digits in the array.
        while (number != 0) {

            // Resize the array when it becomes full.
            if (index == maxDigit) {

                // Increase the array size by 10.
                maxDigit = maxDigit + 10;

                // Create a temporary array.
                int[] temp = new int[maxDigit];

                // Copy existing digits into the new array.
                for (int i = 0; i < digits.length; i++) {
                    temp[i] = digits[i];
                }

                // Assign the new array.
                digits = temp;
            }

            // Store the last digit.
            digits[index] = number % 10;

            // Remove the last digit.
            number = number / 10;

            // Move to the next position.
            index++;
        }

        // Initialize largest and second largest digits.
        int largest = -1;
        int secondLargest = -1;

        // Find the largest and second largest digits.
        for (int i = 0; i < index; i++) {

            if (digits[i] > largest) {
                secondLargest = largest;
                largest = digits[i];

            } else if (digits[i] > secondLargest && digits[i] < largest) {
                secondLargest = digits[i];
            }
        }

        // Display the results.
        System.out.println("Largest digit: " + largest);

        if (secondLargest == -1) {
            System.out.println("No second largest distinct digit.");
        } else {
            System.out.println("Second largest digit: " + secondLargest);
        }

        // Close the Scanner.
        input.close();
    }
}
