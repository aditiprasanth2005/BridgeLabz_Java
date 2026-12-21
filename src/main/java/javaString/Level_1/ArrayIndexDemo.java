package javaString.Level_1;

import java.util.Scanner;

/*
 * Question 8 - ArrayIndexOutOfBoundsException
 * Input: Names of people
 * Output: Demonstrate and handle ArrayIndexOutOfBoundsException
 * Hint => Access an index larger than the array length and handle
 *         the exception using try-catch.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class ArrayIndexDemo {

    // Method to generate ArrayIndexOutOfBoundsException
    static void generateException(String[] names) {

        System.out.println(names[names.length]);
    }

    // Method to demonstrate exception handling
    static void handleException(String[] names) {

        try {
            System.out.println(names[names.length]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("ArrayIndexOutOfBoundsException handled.");
        } catch (RuntimeException e) {
            System.out.println("RuntimeException handled.");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] names = new String[3];

        // Accept three names from the user
        for (int i = 0; i < names.length; i++) {
            System.out.print("Enter name " + (i + 1) + ": ");
            names[i] = sc.next();
        }

        // Call the handling method with the names array
        handleException(names);

        System.out.println("Program continues successfully.");

        sc.close();
    }
}