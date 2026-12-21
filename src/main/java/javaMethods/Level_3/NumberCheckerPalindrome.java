package javaMethods.Level_3;

import java.util.Scanner;

/*
 * Question 4 - Palindrome and Duck Number
 * Input: An integer
 * Output: Palindrome and Duck number status
 * Hint => Reverse the digits array and compare arrays.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class NumberCheckerPalindrome {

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

    static int[] reverseArray(int[] digits) {

        int[] reversed = new int[digits.length];

        for (int i = 0; i < digits.length; i++) {
            reversed[i] = digits[digits.length - 1 - i];
        }

        return reversed;
    }

    static boolean compareArrays(int[] first, int[] second) {

        if (first.length != second.length) {
            return false;
        }

        for (int i = 0; i < first.length; i++) {
            if (first[i] != second[i]) {
                return false;
            }
        }

        return true;
    }

    static boolean isPalindrome(int[] digits) {

        int[] reversed = reverseArray(digits);

        return compareArrays(digits, reversed);
    }

    static boolean isDuck(int[] digits) {

        for (int i = 0; i < digits.length; i++) {
            if (digits[i] != 0) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int number = sc.nextInt();

        int[] digits = getDigits(number);

        System.out.println("Palindrome: " + isPalindrome(digits));
        System.out.println("Duck Number: " + isDuck(digits));

        sc.close();
    }
}