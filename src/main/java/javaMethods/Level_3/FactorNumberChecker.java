package javaMethods.Level_3;

/*
 * Question 6 - Factor Number Checker
 * Input: A positive integer number
 * Output: Factors, greatest factor, sum, product, product of cubes,
 *         perfect, abundant, deficient and strong number checks
 * Hint => Use two loops to count factors and store them in an array.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class FactorNumberChecker {

    // Method to count and store all factors of a number
    static int[] getFactors(int number) {

        int count = 0;

        // First loop counts the total number of factors
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                count++;
            }
        }

        int[] factors = new int[count];
        int index = 0;

        // Second loop stores all factors in the array
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                factors[index] = i;
                index++;
            }
        }

        return factors;
    }

    // Method to find the greatest factor
    static int findGreatestFactor(int[] factors) {

        return factors[factors.length - 1];
    }

    // Method to calculate the sum of all factors
    static int findSum(int[] factors) {

        int sum = 0;

        for (int i = 0; i < factors.length; i++) {
            sum += factors[i];
        }

        return sum;
    }

    // Method to calculate the product of all factors
    static long findProduct(int[] factors) {

        long product = 1;

        for (int i = 0; i < factors.length; i++) {
            product *= factors[i];
        }

        return product;
    }

    // Method to calculate the product of cubes of all factors
    static double findCubeProduct(int[] factors) {

        double product = 1;

        for (int i = 0; i < factors.length; i++) {
            product *= Math.pow(factors[i], 3);
        }

        return product;
    }

    // Method to calculate the sum of proper factors
    static int findProperFactorSum(int[] factors, int number) {

        int sum = 0;

        for (int i = 0; i < factors.length; i++) {
            if (factors[i] != number) {
                sum += factors[i];
            }
        }

        return sum;
    }

    // Method to check perfect, abundant and deficient numbers
    static String checkFactorType(int number, int properSum) {

        if (properSum == number) {
            return "Perfect Number";
        } else if (properSum > number) {
            return "Abundant Number";
        } else {
            return "Deficient Number";
        }
    }

    // Method to calculate the factorial of a digit
    static int factorial(int digit) {

        int fact = 1;

        for (int i = 1; i <= digit; i++) {
            fact *= i;
        }

        return fact;
    }

    // Method to check whether a number is Strong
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

        int number = 6;

        int[] factors = getFactors(number);

        System.out.println("Number: " + number);

        System.out.print("Factors: ");

        for (int i = 0; i < factors.length; i++) {
            System.out.print(factors[i] + " ");
        }

        int properSum = findProperFactorSum(factors, number);

        System.out.println("\nGreatest Factor: " + findGreatestFactor(factors));
        System.out.println("Sum of Factors: " + findSum(factors));
        System.out.println("Product of Factors: " + findProduct(factors));
        System.out.println("Product of Cubes: " + findCubeProduct(factors));

        System.out.println("Number Type: " + checkFactorType(number, properSum));
        System.out.println("Strong Number: " + isStrong(number));
    }
}