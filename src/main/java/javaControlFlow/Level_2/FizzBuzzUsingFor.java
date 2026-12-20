
package javaControlFlow.Level_2;

/*
 * Question 5 - Implement FizzBuzz using a for loop.
 * Input: A positive integer.
 * Output: Numbers from 1 to the entered number with FizzBuzz rules.
 * Hint => Check divisibility using the modulus operator.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class FizzBuzzUsingFor {
    public static void main(String[] args) {

        // Create a Scanner object.
        Scanner input = new Scanner(System.in);

        // Get the limit from the user.
        System.out.print("Enter a positive number: ");
        int number = input.nextInt();

        // Validate the input.
        if (number <= 0) {
            System.out.println("Please enter a positive number.");
        } else {

            // Iterate from 1 to the entered number.
            for (int i = 1; i <= number; i++) {

                // Check multiples of both 3 and 5 first.
                if (i % 3 == 0 && i % 5 == 0) {
                    System.out.println("FizzBuzz");
                } else if (i % 3 == 0) {

                    // Print Fizz for multiples of 3.
                    System.out.println("Fizz");
                } else if (i % 5 == 0) {

                    // Print Buzz for multiples of 5.
                    System.out.println("Buzz");
                } else {

                    // Print the number if no condition matches.
                    System.out.println(i);
                }
            }
        }

        // Close the Scanner object.
        input.close();
    }
}
