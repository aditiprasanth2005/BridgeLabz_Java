package javaMethods.Level_3;

/*
 * Question 3 - Number Checker Frequency
 * Input: An integer number
 * Output: Sum of digits, sum of squares, Harshad check and digit frequency
 * Hint => Use a digits array and a 2D array to store digit frequencies.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class NumberCheckerFrequency {

    // Method to count the number of digits
    static int countDigits(int number) {

        int count = 0;

        while (number > 0) {
            count++;
            number /= 10;
        }

        return count;
    }

    // Method to store digits in an array
    static int[] getDigits(int number, int count) {

        int[] digits = new int[count];

        for (int i = count - 1; i >= 0; i--) {
            digits[i] = number % 10;
            number /= 10;
        }

        return digits;
    }

    // Method to calculate the sum of digits
    static int findDigitSum(int[] digits) {

        int sum = 0;

        for (int i = 0; i < digits.length; i++) {
            sum += digits[i];
        }

        return sum;
    }

    // Method to calculate the sum of squares of digits
    static double findSquareSum(int[] digits) {

        double sum = 0;

        for (int i = 0; i < digits.length; i++) {
            sum += Math.pow(digits[i], 2);
        }

        return sum;
    }

    // Method to check whether the number is a Harshad number
    static boolean isHarshad(int number, int[] digits) {

        int sum = findDigitSum(digits);

        return sum != 0 && number % sum == 0;
    }

    // Method to calculate the frequency of each digit
    static int[][] findFrequency(int[] digits) {

        int[][] frequency = new int[10][2];

        // Initialize the first column with digits from 0 to 9
        for (int i = 0; i < 10; i++) {
            frequency[i][0] = i;
        }

        // Count how many times each digit occurs
        for (int i = 0; i < digits.length; i++) {
            frequency[digits[i]][1]++;
        }

        return frequency;
    }

    public static void main(String[] args) {

        int number = 21;

        int count = countDigits(number);
        int[] digits = getDigits(number, count);

        int sum = findDigitSum(digits);
        double squareSum = findSquareSum(digits);

        int[][] frequency = findFrequency(digits);

        System.out.println("Number: " + number);
        System.out.println("Sum of Digits: " + sum);
        System.out.println("Sum of Squares: " + squareSum);
        System.out.println("Harshad Number: " + isHarshad(number, digits));

        System.out.println("\nDigit\tFrequency");

        for (int i = 0; i < 10; i++) {
            if (frequency[i][1] > 0) {
                System.out.println(frequency[i][0] + "\t" + frequency[i][1]);
            }
        }
    }
}