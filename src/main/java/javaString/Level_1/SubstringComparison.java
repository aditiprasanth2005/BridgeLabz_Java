package javaString.Level_1;

import java.util.Scanner;

/*
 * Question 2 - Substring Comparison
 * Input: String, start index and end index
 * Output: Substring using charAt() and substring()
 * Hint => Extract characters using a loop.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class SubstringComparison {

    static String createSubstring(String text, int start, int end) {

        String result = "";

        for (int i = start; i < end; i++) {
            result += text.charAt(i);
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
        String text = sc.next();

        System.out.print("Enter start index: ");
        int start = sc.nextInt();

        System.out.print("Enter end index: ");
        int end = sc.nextInt();

        if (start < 0 || end > text.length() || start > end) {
            System.out.println("Invalid indexes.");
        } else {

            String userResult = createSubstring(text, start, end);
            String builtInResult = text.substring(start, end);

            System.out.println("User Substring: " + userResult);
            System.out.println("Built-in Substring: " + builtInResult);
            System.out.println("Equal: " +
                    compareStrings(userResult, builtInResult));
        }

        sc.close();
    }
}