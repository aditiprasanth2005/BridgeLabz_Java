
package javaArray.Level_1;

/*
 * Question 10 - Store FizzBuzz results in a String array.
 * Input: A positive integer.
 * Output: Numbers, Fizz, Buzz or FizzBuzz at each position.
 * Hint => Multiples of 3 are Fizz, 5 are Buzz and both are FizzBuzz.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class FizzBuzzArray {
    public static void main(String[] args) {

        // Create a Scanner object.
        Scanner input = new Scanner(System.in);

        // Get a positive number from the user.
        System.out.print("Enter a positive number: ");
        int number = input.nextInt();

        // Validate the number.
        if (number <= 0) {
            System.out.println("Invalid number.");
            input.close();
            return;
        }

        // Create a String array to store FizzBuzz results.
        String[] results = new String[number];

        // Generate FizzBuzz results and store them in the array.
        for (int i = 1; i <= number; i++) {

            if (i % 3 == 0 && i % 5 == 0) {
                results[i - 1] = "FizzBuzz";

            } else if (i % 3 == 0) {
                results[i - 1] = "Fizz";

            } else if (i % 5 == 0) {
                results[i - 1] = "Buzz";

            } else {
                results[i - 1] = String.valueOf(i);
            }
        }

        // Display the results with their positions.
        for (int i = 0; i < results.length; i++) {
            System.out.println("Position " + (i + 1) + " = " + results[i]);
        }

        // Close the Scanner.
        input.close();
    }
}
