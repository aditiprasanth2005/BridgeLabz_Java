package javaString.Level_1;

import java.util.Scanner;

/*
 * Question 6 - IllegalArgumentException
 * Input: A string
 * Output: Demonstrate invalid substring arguments
 * Hint => Set start index greater than end index.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class IllegalArgumentDemo {

    static void generateException(String text) {
        System.out.println(text.substring(4, 2));
    }

    static void handleException(String text) {

        try {
            System.out.println(text.substring(4, 2));
        } catch (IllegalArgumentException e) {
            System.out.println("IllegalArgumentException handled.");
        } catch (RuntimeException e) {
            System.out.println("Runtime exception handled.");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter text with at least 5 characters: ");
        String text = sc.nextLine();

        if (text.length() >= 5) {
            handleException(text);
        } else {
            System.out.println("Please enter at least 5 characters.");
        }

        sc.close();
    }
}