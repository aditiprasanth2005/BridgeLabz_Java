package javaMethods.Level_3;

/*
 * Question 4 - Number Checker Palindrome
 * Input: An integer number
 * Output: Reversed digits, palindrome check and Duck number check
 * Hint => Store digits in an array, reverse the array and compare arrays.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class NumberCheckerPalindrome {

    // Method to count the digits in a number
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

    // Method to reverse the digits array
    static int[] reverseArray(int[] digits) {

        int[] reverse = new int[digits.length];

        for (int i = 0; i < digits.length; i++) {
            reverse[i] = digits[digits.length - 1 - i];
        }

        return reverse;
    }

    // Method to compare two arrays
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

    // Method to check whether the number is a palindrome
    static boolean isPalindrome(int[] digits) {

        int[] reverse = reverseArray(digits);

        return compareArrays(digits, reverse);
    }

    // Method to check whether the number is a Duck number
    static boolean isDuck(int[] digits) {

        for (int i = 0; i < digits.length; i++) {
            if (digits[i] != 0) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {

        int number = 121;

        int count = countDigits(number);
        int[] digits = getDigits(number, count);

        int[] reverse = reverseArray(digits);

        System.out.println("Number: " + number);

        System.out.print("Reversed Digits: ");

        for (int i = 0; i < reverse.length; i++) {
            System.out.print(reverse[i]);
        }

        System.out.println("\nPalindrome: " + isPalindrome(digits));
        System.out.println("Duck Number: " + isDuck(digits));
    }
}