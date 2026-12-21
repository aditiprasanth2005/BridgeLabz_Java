package javaString.Level_1;

import java.util.Scanner;

/*
 * Question 10 - Lowercase Conversion
 * Input: A complete sentence
 * Output: Lowercase text
 * Hint => Convert uppercase ASCII characters by adding 32.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class LowercaseConversion {

    static String convertLowercase(String text) {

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

    static boolean compareStrings(String a, String b) {

        if (a.length() != b.length()) {
            return false;
        }

        for (int i = 0; i < a.length(); i++) {
            if (a.charAt(i) != b.charAt(i)) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter text: ");
        String text = sc.nextLine();

        String userResult = convertLowercase(text);
        String builtInResult = text.toLowerCase();

        System.out.println("User Result: " + userResult);
        System.out.println("Built-in Result: " + builtInResult);

        System.out.println("Equal: " +
                compareStrings(userResult, builtInResult));

        sc.close();
    }
}