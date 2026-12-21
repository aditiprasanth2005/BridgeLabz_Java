package javaString.Level_1;

import java.util.Scanner;

/*
 * Question 1 - Compare Two Strings
 * Input: Two strings
 * Output: Comparison using charAt() and equals()
 * Hint => Compare each character and check string lengths.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class StringComparison {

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

        System.out.print("Enter first string: ");
        String first = sc.next();

        System.out.print("Enter second string: ");
        String second = sc.next();

        boolean userResult = compareStrings(first, second);
        boolean builtInResult = first.equals(second);

        System.out.println("User Method: " + userResult);
        System.out.println("Built-in Method: " + builtInResult);

        sc.close();
    }
}