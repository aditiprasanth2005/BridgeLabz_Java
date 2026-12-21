package javaString.Level_3;

import java.util.Scanner;

/*
 * Question 7 - String Palindrome
 * Input: A string
 * Output: Palindrome result using three different methods
 * Hint => Use two-pointer comparison, recursion and character arrays
 *         to check whether the text reads the same forward and backward.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class StringPalindrome {

    // Logic 1: Method to check palindrome using start and end indexes
    static boolean checkPalindrome(String text) {

        int start = 0;
        int end = text.length() - 1;

        while (start < end) {

            if (text.charAt(start) != text.charAt(end)) {
                return false;
            }

            start++;
            end--;
        }

        return true;
    }

    // Logic 2: Recursive method to check palindrome
    static boolean checkPalindromeRecursive(String text, int start, int end) {

        // Base condition: all character pairs have been compared
        if (start >= end) {
            return true;
        }

        if (text.charAt(start) != text.charAt(end)) {
            return false;
        }

        // Compare the next pair of characters recursively
        return checkPalindromeRecursive(text, start + 1, end - 1);
    }

    // Method to reverse a string using charAt()
    static String reverseString(String text) {

        String reverse = "";

        for (int i = text.length() - 1; i >= 0; i--) {
            reverse += text.charAt(i);
        }

        return reverse;
    }

    // Logic 3: Method to compare original and reversed character arrays
    static boolean checkPalindromeArray(String text) {

        char[] original = text.toCharArray();
        String reverseText = reverseString(text);
        char[] reverse = reverseText.toCharArray();

        if (original.length != reverse.length) {
            return false;
        }

        for (int i = 0; i < original.length; i++) {
            if (original[i] != reverse[i]) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        // Perform palindrome checks using all three approaches
        boolean result1 = checkPalindrome(text);
        boolean result2 = checkPalindromeRecursive(text, 0, text.length() - 1);
        boolean result3 = checkPalindromeArray(text);

        System.out.println("Using Two Pointers: " + result1);
        System.out.println("Using Recursion: " + result2);
        System.out.println("Using Character Arrays: " + result3);

        sc.close();
    }
}