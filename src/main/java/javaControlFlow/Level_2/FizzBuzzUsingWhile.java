
package javaControlFlow.Level_2;

/*
 * Question 6 - Implement FizzBuzz using a while loop.
 * Input: A positive integer.
 * Output: Numbers from 1 to the entered number with FizzBuzz rules.
 * Hint => Use a while loop and increment the counter.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class FizzBuzzUsingWhile {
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

            // Initialize the counter.
            int i = 1;

            // Repeat until the counter exceeds the entered number.
            while (i <= number) {

                // Check multiples of both 3 and 5.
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

                // Increment the counter.
                i++;
            }
        }

        // Close the Scanner object.
        input.close();
    }
}
