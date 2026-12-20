
package javaArray.Level_1;

/*
 * Question 7 - Store odd and even numbers in separate arrays.
 * Input: A natural number.
 * Output: Odd and even numbers between 1 and the given number.
 * Hint => Use separate arrays and index variables.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class OddEvenArrays {
    public static void main(String[] args) {

        // Create a Scanner object.
        Scanner input = new Scanner(System.in);

        // Get a natural number from the user.
        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        // Validate the number.
        if (number <= 0) {
            System.out.println("Invalid number.");
            input.close();
            return;
        }

        // Create arrays to store odd and even numbers.
        int[] odd = new int[number / 2 + 1];
        int[] even = new int[number / 2 + 1];

        // Initialize index variables.
        int oddIndex = 0;
        int evenIndex = 0;

        // Separate odd and even numbers.
        for (int i = 1; i <= number; i++) {

            if (i % 2 == 0) {

                // Store even number.
                even[evenIndex] = i;
                evenIndex++;

            } else {

                // Store odd number.
                odd[oddIndex] = i;
                oddIndex++;
            }
        }

        // Display odd numbers.
        System.out.println("Odd numbers:");

        for (int i = 0; i < oddIndex; i++) {
            System.out.print(odd[i] + " ");
        }

        // Display even numbers.
        System.out.println("\nEven numbers:");

        for (int i = 0; i < evenIndex; i++) {
            System.out.print(even[i] + " ");
        }

        // Close the Scanner.
        input.close();
    }
}
