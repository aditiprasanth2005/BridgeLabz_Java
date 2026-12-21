package javaString.Level_1;

/*
 * Question 4 - NullPointerException
 * Input: None
 * Output: Demonstrate and handle NullPointerException
 * Hint => Access a String method on a null reference.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class NullPointerDemo {

    static void generateException() {

        String text = null;

        // Calling a method on null generates NullPointerException
        System.out.println(text.length());
    }

    static void handleException() {

        String text = null;

        try {
            System.out.println(text.length());
        } catch (NullPointerException e) {
            System.out.println("NullPointerException handled.");
        }
    }

    public static void main(String[] args) {

        // Calling generateException() would terminate the program.
        // Uncomment this separately to observe the exception.

        handleException();
    }
}