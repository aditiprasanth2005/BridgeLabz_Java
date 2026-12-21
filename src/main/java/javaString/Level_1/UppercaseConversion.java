package javaString.Level_1;

import java.util.Scanner;

/*
 * Question 9 - Uppercase Conversion
 * Input: A complete sentence
 * Output: Uppercase text
 * Hint => Convert lowercase ASCII characters by subtracting 32.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class UppercaseConversion {

    static String convertUppercase(String text) {

        String result = "";

        for (int i = 0; i < text.length(); i++) {

            char ch = text.charAt(i);

            if (ch >= 'a' && ch <= 'z') {
                ch = (char) (ch - 32);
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

        String userResult = convertUppercase(text);
        String builtInResult = text.toUpperCase();

        System.out.println("User Result: " + userResult);
        System.out.println("Built-in Result: " + builtInResult);

        System.out.println("Equal: " +
                compareStrings(userResult, builtInResult));

        sc.close();
    }
}