package javaString.Level_1;

import java.util.Scanner;

/*
 * Question 1 - String Comparison
 * Input: Two strings
 * Output: Compare strings using charAt() and equals()
 * Hint => Create a method to compare two strings character by character
 *         and verify the result using the built-in equals() method.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class StringComparison {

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

        System.out.print("Enter first string: ");
        String first = sc.next();

        System.out.print("Enter second string: ");
        String second = sc.next();

        // Compare strings using user-defined and built-in methods
        boolean userResult = compareStrings(first, second);
        boolean builtInResult = first.equals(second);

        System.out.println("User Defined Result: " + userResult);
        System.out.println("Built-in Result: " + builtInResult);

        System.out.println("Both Results Match: " + (userResult == builtInResult));

        sc.close();
    }
}