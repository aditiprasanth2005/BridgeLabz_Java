package javaString.Level_2;

import java.util.Scanner;

/*
 * Question 1 - String Length
 * Input: A string
 * Output: Length of the string using user-defined and built-in methods
 * Hint => Use an infinite loop with charAt() and handle the exception
 *         when the index exceeds the string length.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class StringLength {

    // Method to calculate string length without using length()
    static int findLength(String text) {

        int count = 0;

        try {
            while (true) {
                text.charAt(count);
                count++;
            }
        } catch (StringIndexOutOfBoundsException e) {
            return count;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.next();

        // Compare user-defined length with built-in length
        int userLength = findLength(text);
        int builtInLength = text.length();

        System.out.println("User Defined Length: " + userLength);
        System.out.println("Built-in Length: " + builtInLength);

        sc.close();
    }
}