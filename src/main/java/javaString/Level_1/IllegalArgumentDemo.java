package javaString.Level_1;

import java.util.Scanner;

/*
 * Question 6 - IllegalArgumentException
 * Input: A string
 * Output: Demonstrate and handle IllegalArgumentException
 * Hint => Use substring() with starting index greater than ending index
 *         and handle the exception using try-catch.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class IllegalArgumentDemo {

    // Method to generate an exception using invalid substring indexes
    static void generateException(String text) {

        text.substring(5, 2);
    }

    // Method to demonstrate exception handling
    static void handleException(String text) {

        try {
            text.substring(5, 2);
        } catch (IllegalArgumentException e) {
            System.out.println("IllegalArgumentException handled.");
        } catch (RuntimeException e) {
            System.out.println("RuntimeException handled.");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string with at least 6 characters: ");
        String text = sc.next();

        if (text.length() < 6) {
            System.out.println("String must contain at least 6 characters.");
            sc.close();
            return;
        }

        // Call the handling method with invalid substring indexes
        handleException(text);

        System.out.println("Program continues successfully.");

        sc.close();
    }
}