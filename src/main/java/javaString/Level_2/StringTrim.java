package javaString.Level_2;

import java.util.Scanner;

/*
 * Question 7 - String Trim
 * Input: A string containing leading and trailing spaces
 * Output: Trimmed string using charAt() and built-in trim()
 * Hint => Find starting and ending indexes without spaces,
 *         create a substring and compare it with trim().
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class StringTrim {

    // Method to find the starting and ending indexes after trimming
    static int[] findTrimIndexes(String text) {

        int start = 0;
        int end = text.length() - 1;

        // Skip spaces from the beginning of the string
        while (start < text.length() && text.charAt(start) == ' ') {
            start++;
        }

        // Skip spaces from the end of the string
        while (end >= start && text.charAt(end) == ' ') {
            end--;
        }

        return new int[]{start, end + 1};
    }

    // Method to create substring using charAt()
    static String createSubstring(String text, int start, int end) {

        String result = "";

        for (int i = start; i < end; i++) {
            result += text.charAt(i);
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

        System.out.print("Enter text with leading and trailing spaces: ");
        String text = sc.nextLine();

        int[] indexes = findTrimIndexes(text);

        // Generate trimmed strings using both approaches
        String userResult = createSubstring(text, indexes[0], indexes[1]);
        String builtInResult = text.trim();

        System.out.println("User Defined Result: " + userResult);
        System.out.println("Built-in Result: " + builtInResult);

        System.out.println("Both Results Match: "
                + compareStrings(userResult, builtInResult));

        sc.close();
    }
}