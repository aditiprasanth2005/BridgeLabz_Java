
package javaArray.Level_2;

/*
 * Question 10 - Find the frequency of each digit in a number.
 * Input: A non-negative integer.
 * Output: Frequency of each digit.
 * Hint => Store digits in an array and use a frequency array of size 10.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class DigitFrequency {
    public static void main(String[] args) {

        // Create a Scanner object.
        Scanner input = new Scanner(System.in);

        // Get a non-negative number.
        System.out.print("Enter a number: ");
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

        // Extract and store each digit.
        for (int i = 0; i < digits.length; i++) {
            digits[i] = number % 10;
            number = number / 10;
        }

        // Create a frequency array for digits 0 to 9.
        int[] frequency = new int[10];

        // Count the frequency of each digit.
        for (int i = 0; i < digits.length; i++) {

            // Increase the count of the corresponding digit.
            frequency[digits[i]]++;
        }

        // Display the frequency of each digit.
        System.out.println("Digit frequencies:");

        for (int i = 0; i < frequency.length; i++) {

            // Display only digits that appear in the number.
            if (frequency[i] > 0) {
                System.out.println(i + " occurs " + frequency[i] + " times.");
            }
        }

        // Close the Scanner.
        input.close();
    }
}
