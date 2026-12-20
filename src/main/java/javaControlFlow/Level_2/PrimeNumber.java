
package javaControlFlow.Level_2;

/*
 * Question 4 - Check whether a number is prime or not.
 * Input: An integer number.
 * Output: Whether the number is prime or not.
 * Hint => Check divisibility from 2 onwards.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class PrimeNumber {
    public static void main(String[] args) {

        // Create a Scanner object to get user input.
        Scanner input = new Scanner(System.in);

        // Get the number from the user.
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Assume the number is prime initially.
        boolean isPrime = true;

        // Numbers less than or equal to 1 are not prime.
        if (number <= 1) {
            isPrime = false;
        } else {

            // Check whether the number is divisible by any number from 2 to number - 1.
            for (int i = 2; i < number; i++) {

                // If remainder is zero, the number has another divisor.
                if (number % i == 0) {
                    isPrime = false;

                    // Stop checking because the number is not prime.
                    break;
                }
            }
        }

        // Display whether the number is prime.
        if (isPrime) {
            System.out.println(number + " is a Prime Number.");
        } else {
            System.out.println(number + " is not a Prime Number.");
        }

        // Close the Scanner object.
        input.close();
    }
}
