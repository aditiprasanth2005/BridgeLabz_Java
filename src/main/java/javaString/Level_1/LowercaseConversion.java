package javaString.Level_1;

import java.util.Scanner;

/*
 * Question 10 - Lowercase Conversion
 * Input: A complete text
 * Output: Convert text to lowercase using charAt() and compare with
 *         the built-in toLowerCase() method.
 * Hint => Convert uppercase characters using ASCII difference of 32.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class LowercaseConversion {

    // Method to convert uppercase characters into lowercase
    static String convertToLowercase(String text) {

        String result = "";

        for (int i = 0; i < text.length(); i++) {

            char ch = text.charAt(i);

            if (ch >= 'A' && ch <= 'Z') {
                ch = (char) (ch + 32);
            }

            result += ch;
        }

        return result;
    }

    // Method to compare two strings using charAt()
    static boolean compareStrings(String first, String second) {

        if (first.length() != second.length()) {
            return false;
        }

        for (int i = 0; i < first.length(); i++) {
            if (first.charAt(i) != second.charAt(i)) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter complete text: ");
        String text = sc.nextLine();

        // Convert text using user-defined and built-in methods
        String userResult = convertToLowercase(text);
        String builtInResult = text.toLowerCase();

        System.out.println("User Defined Result: " + userResult);
        System.out.println("Built-in Result: " + builtInResult);

        System.out.println("Both Results Match: "
                + compareStrings(userResult, builtInResult));

        sc.close();
    }
}