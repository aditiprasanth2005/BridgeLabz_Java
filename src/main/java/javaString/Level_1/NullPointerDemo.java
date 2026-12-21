package javaString.Level_1;

/*
 * Question 4 - NullPointerException
 * Input: A null string reference
 * Output: Demonstrate and handle NullPointerException
 * Hint => Initialize a string to null and access a String method
 *         using try-catch to handle the exception.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class NullPointerDemo {

    // Method to generate NullPointerException
    static void generateException() {

        String text = null;

        System.out.println(text.length());
    }

    // Method to demonstrate exception handling
    static void handleException() {

        String text = null;

        try {
            System.out.println("Length: " + text.length());
        } catch (NullPointerException e) {
            System.out.println("NullPointerException handled.");
        }
    }

    public static void main(String[] args) {

        // Call the handling method to prevent abnormal program termination
        handleException();

        System.out.println("Program continues successfully.");
    }
}