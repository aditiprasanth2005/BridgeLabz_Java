package javaMethods.Level_2;

/*
 * Question 2 - Calculate sum using recursion and formula.
 * Input: A natural number.
 * Output: Both sums and their comparison.
 * Hint => Use recursion and n * (n + 1) / 2.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class RecursiveSum {

    // Method to calculate sum using recursion.
    public static int recursiveSum(int number) {

        // Base condition.
        if (number == 1) {
            return 1;
        }

        // Add number to the previous sum.
        return number + recursiveSum(number - 1);
    }

    // Method to calculate sum using formula.
    public static int formulaSum(int number) {
        return number * (number + 1) / 2;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        if (number <= 0) {
            System.out.println("Invalid number.");
        } else {

            int result1 = recursiveSum(number);
            int result2 = formulaSum(number);

            System.out.println("Recursive sum: " + result1);
            System.out.println("Formula sum: " + result2);

            if (result1 == result2) {
                System.out.println("Both results are equal.");
            } else {
                System.out.println("Results are different.");
            }
        }

        input.close();
    }
}