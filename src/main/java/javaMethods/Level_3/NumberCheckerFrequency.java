package javaMethods.Level_3;

import java.util.Scanner;

/*
 * Question 3 - Digit Sum, Square Sum and Frequency
 * Input: An integer
 * Output: Sum, square sum, Harshad status and digit frequency
 * Hint => Use a digits array and a 2D frequency array.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class NumberCheckerFrequency {

    static int countDigits(int number) {

        int count = 0;

        while (number > 0) {
            count++;
            number /= 10;
        }

        return count;
    }

    static int[] getDigits(int number) {

        int[] digits = new int[countDigits(number)];

        for (int i = digits.length - 1; i >= 0; i--) {
            digits[i] = number % 10;
            number /= 10;
        }

        return digits;
    }

    static int findSum(int[] digits) {

        int sum = 0;

        for (int i = 0; i < digits.length; i++) {
            sum += digits[i];
        }

        return sum;
    }

    static double findSquareSum(int[] digits) {

        double sum = 0;

        for (int i = 0; i < digits.length; i++) {
            sum += Math.pow(digits[i], 2);
        }

        return sum;
    }

    static boolean isHarshad(int number, int[] digits) {

        int sum = findSum(digits);

        return sum != 0 && number % sum == 0;
    }

    static int[][] findFrequency(int[] digits) {

        int[][] frequency = new int[10][2];

        for (int i = 0; i < 10; i++) {
            frequency[i][0] = i;
        }

        for (int i = 0; i < digits.length; i++) {
            frequency[digits[i]][1]++;
        }

        return frequency;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        int[] digits = getDigits(number);

        System.out.println("Sum of Digits: " + findSum(digits));
        System.out.println("Sum of Squares: " + findSquareSum(digits));
        System.out.println("Harshad Number: " + isHarshad(number, digits));

        int[][] frequency = findFrequency(digits);

        System.out.println("Digit Frequency:");

        for (int i = 0; i < 10; i++) {
            if (frequency[i][1] > 0) {
                System.out.println(frequency[i][0] + " : " + frequency[i][1]);
            }
        }

        sc.close();
    }
}