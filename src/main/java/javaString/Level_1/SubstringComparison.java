package javaString.Level_1;

import java.util.Scanner;

/*
 * Question 2 - Substring Comparison
 * Input: A string, starting index and ending index
 * Output: Substring using charAt() and built-in substring()
 * Hint => Create a substring using charAt(), compare it with
 *         the built-in substring() result.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class SubstringComparison {

    // Method to create a substring using charAt()
    static String createSubstring(String text, int start, int end) {

        String result = "";

        for (int i = start; i < end; i++) {
            result += text.charAt(i);
        }

        return result;
    }

    // Method to compare two strings character by character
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

        System.out.print("Enter a string: ");
        String text = sc.next();

        System.out.print("Enter starting index: ");
        int start = sc.nextInt();

        System.out.print("Enter ending index: ");
        int end = sc.nextInt();

        if (start < 0 || end > text.length() || start > end) {
            System.out.println("Invalid indexes.");
            sc.close();
            return;
        }

        // Generate substring using both approaches
        String userSubstring = createSubstring(text, start, end);
        String builtInSubstring = text.substring(start, end);

        System.out.println("User Defined Substring: " + userSubstring);
        System.out.println("Built-in Substring: " + builtInSubstring);

        System.out.println("Both Results Match: "
                + compareStrings(userSubstring, builtInSubstring));

        sc.close();
    }
}