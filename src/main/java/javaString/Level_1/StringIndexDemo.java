package javaString.Level_1;

import java.util.Scanner;

/*
 * Question 5 - StringIndexOutOfBoundsException
 * Input: A string
 * Output: Demonstrate and handle invalid string index
 * Hint => Access an index beyond the string length.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class StringIndexDemo {

    static void generateException(String text) {
        System.out.println(text.charAt(text.length()));
    }

    static void handleException(String text) {

        try {
            System.out.println(text.charAt(text.length()));
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("String index exception handled.");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter text: ");
        String text = sc.nextLine();

        // Call generateException() separately to observe the exception.
        handleException(text);

        sc.close();
    }
}