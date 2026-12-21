package javaString.Level_1;

import java.util.Scanner;

/*
 * Question 7 - NumberFormatException
 * Input: A string containing non-numeric characters
 * Output: Demonstrate and handle NumberFormatException
 * Hint => Use Integer.parseInt() to convert text into an integer
 *         and handle the exception using try-catch.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class NumberFormatDemo {

    // Method to generate NumberFormatException
    static void generateException(String text) {

        int number = Integer.parseInt(text);
        System.out.println("Number: " + number);
    }

    // Method to demonstrate exception handling
    static void handleException(String text) {

        try {
            int number = Integer.parseInt(text);
            System.out.println("Number: " + number);
        } catch (NumberFormatException e) {
            System.out.println("NumberFormatException handled.");
        } catch (RuntimeException e) {
            System.out.println("RuntimeException handled.");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a text: ");
        String text = sc.next();

        // Call the handling method to safely convert the input
        handleException(text);

        System.out.println("Program continues successfully.");

        sc.close();
    }
}