package javaMethods.Level_2;

import java.util.Scanner;

/*
 * Question 9 - Number Analysis
 * Input: Five numbers
 * Output: Positive/negative, even/odd and comparison result
 * Hint => Use separate methods for each operation.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class NumberAnalysis {

    // Method to identify positive or negative number
    static String checkPositiveNegative(int number) {

        if (number > 0) {
            return "Positive";
        } else if (number < 0) {
            return "Negative";
        } else {
            return "Zero";
        }
    }

    // Method to identify even or odd number
    static String checkEvenOdd(int number) {

        if (number % 2 == 0) {
            return "Even";
        } else {
            return "Odd";
        }
    }

    // Method to compare first and last numbers
    static int compareNumbers(int first, int last) {

        if (first > last) {
            return 1;
        } else if (first == last) {
            return 0;
        } else {
            return -1;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] numbers = new int[5];

        // Accept five numbers
        for (int i = 0; i < 5; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = sc.nextInt();
        }

        // Analyse each number
        for (int i = 0; i < 5; i++) {

            System.out.println("Number: " + numbers[i]);

            String result = checkPositiveNegative(numbers[i]);
            System.out.println(result);

            // Check even or odd only for positive numbers
            if (numbers[i] > 0) {
                System.out.println(checkEvenOdd(numbers[i]));
            }
        }

        // Compare first and last numbers
        int comparison = compareNumbers(numbers[0], numbers[4]);

        System.out.println("Comparison result: " + comparison);

        sc.close();
    }
}