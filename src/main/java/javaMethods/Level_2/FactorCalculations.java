package javaMethods.Level_2;

/*
 * Question 1 - Find factors, sum, product and sum of squares.
 * Input: A positive integer.
 * Output: Factors and their calculations.
 * Hint => Use separate methods for factors, sum, product and squares.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class FactorCalculations {

    // Method to find and return factors.
    public static int[] findFactors(int number) {

        int count = 0;

        // Count the number of factors.
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                count++;
            }
        }

        // Create an array to store factors.
        int[] factors = new int[count];
        int index = 0;

        // Store the factors.
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                factors[index] = i;
                index++;
            }
        }

        return factors;
    }

    // Method to calculate sum of factors.
    public static int findSum(int[] factors) {
        int sum = 0;

        for (int i = 0; i < factors.length; i++) {
            sum += factors[i];
        }

        return sum;
    }

    // Method to calculate product of factors.
    public static long findProduct(int[] factors) {
        long product = 1;

        for (int i = 0; i < factors.length; i++) {
            product *= factors[i];
        }

        return product;
    }

    // Method to calculate sum of squares.
    public static int findSumOfSquares(int[] factors) {
        int sum = 0;

        for (int i = 0; i < factors.length; i++) {
            sum += Math.pow(factors[i], 2);
        }

        return sum;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = input.nextInt();

        if (number <= 0) {
            System.out.println("Invalid number.");
        } else {

            int[] factors = findFactors(number);

            System.out.println("Factors:");

            for (int i = 0; i < factors.length; i++) {
                System.out.print(factors[i] + " ");
            }

            System.out.println("\nSum: " + findSum(factors));
            System.out.println("Product: " + findProduct(factors));
            System.out.println("Sum of squares: " + findSumOfSquares(factors));
        }

        input.close();
    }
}