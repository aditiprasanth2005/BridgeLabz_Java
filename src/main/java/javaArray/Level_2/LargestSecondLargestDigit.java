
package javaArray.Level_2;

/*
 * Question 3 - Find the largest and second largest digits.
 * Input: A positive integer.
 * Output: Largest and second largest digits.
 * Hint => Store digits in an array of maximum size 10.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class LargestSecondLargestDigit {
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

        // Create an array to store digits.
        int maxDigit = 10;
        int[] digits = new int[maxDigit];

        // Initialize the index.
        int index = 0;

        // Store digits in the array.
        while (number != 0 && index < maxDigit) {

            // Extract the last digit.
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

        // Display the largest digit.
        System.out.println("Largest digit: " + largest);

        // Display the second largest distinct digit.
        if (secondLargest == -1) {
            System.out.println("No second largest distinct digit.");
        } else {
            System.out.println("Second largest digit: " + secondLargest);
        }

        // Close the Scanner.
        input.close();
    }
}
