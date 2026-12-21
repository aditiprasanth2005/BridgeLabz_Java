package javaMethods.Level_2;

import java.util.Arrays;

/*
 * Question 12 - Random Number Analysis
 * Input: Size of the array (5)
 * Output: Average, minimum and maximum
 * Hint => Use Math.random(), Math.min() and Math.max().
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class RandomNumberAnalysis {

    // Method to generate an array of 4-digit random numbers
    static int[] generate4DigitRandomArray(int size) {

        int[] numbers = new int[size];

        // Generate random 4-digit numbers
        for (int i = 0; i < size; i++) {
            numbers[i] = (int) (Math.random() * 9000) + 1000;
        }

        return numbers;
    }

    // Method to calculate average, minimum and maximum
    static double[] findAverageMinMax(int[] numbers) {

        double sum = 0;

        int minimum = numbers[0];
        int maximum = numbers[0];

        // Calculate sum, minimum and maximum
        for (int i = 0; i < numbers.length; i++) {

            sum = sum + numbers[i];

            minimum = (int) Math.min(minimum, numbers[i]);

            maximum = (int) Math.max(maximum, numbers[i]);
        }

        double average = sum / numbers.length;

        // Store results in an array
        double[] results = {average, minimum, maximum};

        return results;
    }

    public static void main(String[] args) {

        // Generate five random numbers
        int[] numbers = generate4DigitRandomArray(5);

        // Display generated numbers
        System.out.println("Random Numbers: " + Arrays.toString(numbers));

        // Calculate average, minimum and maximum
        double[] results = findAverageMinMax(numbers);

        // Display results
        System.out.println("Average: " + results[0]);
        System.out.println("Minimum: " + results[1]);
        System.out.println("Maximum: " + results[2]);
    }
}