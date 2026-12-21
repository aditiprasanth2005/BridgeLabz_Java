package javaString.Level_3;

import java.util.Scanner;

/*
 * Question 3 - First Non-Repeating Character
 * Input: A string
 * Output: First character that occurs only once
 * Hint => Use an array of size 256 to store ASCII character frequencies.
 *         Traverse the string to find the first character with frequency 1.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class FirstNonRepeatingCharacter {

    // Method to find the first non-repeating character
    static char findFirstNonRepeating(String text) {

        int[] frequency = new int[256];

        // Count the frequency of every character using ASCII values
        for (int i = 0; i < text.length(); i++) {
            frequency[text.charAt(i)]++;
        }

        // Find the first character whose frequency is exactly one
        for (int i = 0; i < text.length(); i++) {

            char ch = text.charAt(i);

            if (frequency[ch] == 1) {
                return ch;
            }
        }

        return '\0';
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        char result = findFirstNonRepeating(text);

        // Display the first non-repeating character
        if (result == '\0') {
            System.out.println("No non-repeating character found.");
        } else {
            System.out.println("First Non-Repeating Character: " + result);
        }

        sc.close();
    }
}