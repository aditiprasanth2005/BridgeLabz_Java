package javaMethods.Level_3;

import java.util.Scanner;

/*
 * Question 6 - Factor Number Checker
 * Input: An integer
 * Output: Factors, greatest factor, sum, product, perfect,
 * abundant, deficient and strong number status
 * Hint => Use a factors array and digit factorials.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class FactorNumberChecker {

    static int[] findFactors(int number) {

        int count = 0;

        // Count the factors
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                count++;
            }
        }

        int[] factors = new int[count];
        int index = 0;

        // Store the factors
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                factors[index] = i;
                index++;
            }
        }

        return factors;
    }

    static int findGreatestFactor(int[] factors) {
        return factors[factors.length - 1];
    }

    static int findSum(int[] factors) {

        int sum = 0;

        for (int i = 0; i < factors.length - 1; i++) {
            sum += factors[i];
        }

        return sum;
    }

    static long findProduct(int[] factors) {

        long product = 1;

        for (int i = 0; i < factors.length; i++) {
            product *= factors[i];
        }

        return product;
    }

    static double findCubeProduct(int[] factors) {

        double product = 1;

        for (int i = 0; i < factors.length; i++) {
            product *= Math.pow(factors[i], 3);
        }

        return product;
    }

    static boolean isPerfect(int number, int[] factors) {
        return findSum(factors) == number;
    }

    static boolean isAbundant(int number, int[] factors) {
        return findSum(factors) > number;
    }

    static boolean isDeficient(int number, int[] factors) {
        return findSum(factors) < number;
    }

    static int factorial(int number) {

        int factorial = 1;

        for (int i = 1; i <= number; i++) {
            factorial *= i;
        }

        return factorial;
    }

    static boolean isStrong(int number) {

        int temp = number;
        int sum = 0;

        while (temp > 0) {

            int digit = temp % 10;

            sum += factorial(digit);

            temp /= 10;
        }

        return sum == number;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        int[] factors = findFactors(number);

        System.out.print("Factors: ");

        for (int i = 0; i < factors.length; i++) {
            System.out.print(factors[i] + " ");
        }

        System.out.println();

        System.out.println("Greatest Factor: " + findGreatestFactor(factors));
        System.out.println("Sum of Proper Factors: " + findSum(factors));
        System.out.println("Product of Factors: " + findProduct(factors));
        System.out.println("Product of Cubes: " + findCubeProduct(factors));

        System.out.println("Perfect: " + isPerfect(number, factors));
        System.out.println("Abundant: " + isAbundant(number, factors));
        System.out.println("Deficient: " + isDeficient(number, factors));
        System.out.println("Strong: " + isStrong(number));

        sc.close();
    }
}