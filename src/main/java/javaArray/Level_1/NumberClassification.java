
package javaArray.Level_1;

/*
 * Question 2 - Check numbers and compare first and last elements.
 * Input: Five integer numbers.
 * Output: Number classification and comparison.
 * Hint => Store five numbers in an array and check each element.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class NumberClassification {
    public static void main(String[] args) {

        // Create a Scanner object.
        Scanner input = new Scanner(System.in);

        // Create an array to store five numbers.
        int[] numbers = new int[5];

        // Get five numbers from the user.
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }

        // Check whether each number is positive, negative or zero.
        for (int i = 0; i < numbers.length; i++) {

            if (numbers[i] > 0) {

                // Check whether the positive number is even or odd.
                if (numbers[i] % 2 == 0) {
                    System.out.println(numbers[i] + " is positive and even.");
                } else {
                    System.out.println(numbers[i] + " is positive and odd.");
                }

            } else if (numbers[i] < 0) {
                System.out.println(numbers[i] + " is negative.");
            } else {
                System.out.println("The number is zero.");
            }
        }

        // Compare the first and last elements.
        if (numbers[0] == numbers[4]) {
            System.out.println("First and last elements are equal.");
        } else if (numbers[0] > numbers[4]) {
            System.out.println("First element is greater.");
        } else {
            System.out.println("Last element is greater.");
        }

        // Close the Scanner.
        input.close();
    }
}
