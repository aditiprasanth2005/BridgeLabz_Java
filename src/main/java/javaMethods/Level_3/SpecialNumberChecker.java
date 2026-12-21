package javaMethods.Level_3;

/*
 * Question 5 - Special Number Checker
 * Input: An integer number
 * Output: Prime, Neon, Spy, Automorphic and Buzz number checks
 * Hint => Create separate static methods to check each special number.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class SpecialNumberChecker {

    // Method to check whether a number is prime
    static boolean isPrime(int number) {

        if (number <= 1) {
            return false;
        }

        for (int i = 2; i <= number / 2; i++) {
            if (number % i == 0) {
                return false;
            }
        }

        return true;
    }

    // Method to check whether a number is Neon
    static boolean isNeon(int number) {

        int square = number * number;
        int sum = 0;

        while (square > 0) {
            sum += square % 10;
            square /= 10;
        }

        return sum == number;
    }

    // Method to check whether a number is Spy
    static boolean isSpy(int number) {

        int sum = 0;
        int product = 1;
        int temp = number;

        while (temp > 0) {
            int digit = temp % 10;

            sum += digit;
            product *= digit;

            temp /= 10;
        }

        return sum == product;
    }

    // Method to check whether a number is Automorphic
    static boolean isAutomorphic(int number) {

        int square = number * number;
        int temp = number;

        while (temp > 0) {

            if (temp % 10 != square % 10) {
                return false;
            }

            temp /= 10;
            square /= 10;
        }

        return true;
    }

    // Method to check whether a number is Buzz
    static boolean isBuzz(int number) {

        return number % 7 == 0 || number % 10 == 7;
    }

    public static void main(String[] args) {

        int number = 7;

        System.out.println("Number: " + number);

        System.out.println("Prime: " + isPrime(number));
        System.out.println("Neon: " + isNeon(number));
        System.out.println("Spy: " + isSpy(number));
        System.out.println("Automorphic: " + isAutomorphic(number));
        System.out.println("Buzz: " + isBuzz(number));
    }
}