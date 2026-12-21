package javaString.Level_1;

import java.util.Scanner;

/*
 * Question 5 - StringIndexOutOfBoundsException
 * Input: A string
 * Output: Demonstrate and handle StringIndexOutOfBoundsException
 * Hint => Access an index beyond the string length using charAt()
 *         and handle the exception using try-catch.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class StringIndexDemo {

    // Method to generate StringIndexOutOfBoundsException
    static void generateException(String text) {

        System.out.println(text.charAt(text.length()));
    }

    // Method to demonstrate exception handling
    static void handleException(String text) {

        try {
            System.out.println(text.charAt(text.length()));
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("StringIndexOutOfBoundsException handled.");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.next();

        // Call the handling method with an invalid string index
        handleException(text);

        System.out.println("Program continues successfully.");

        sc.close();
    }
}