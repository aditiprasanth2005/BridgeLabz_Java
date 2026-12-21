package javaString.Level_3;

import java.util.Scanner;

/*
 * Question 2 - Unique Characters
 * Input: A string
 * Output: All unique characters in the string
 * Hint => Find string length without length(), use nested loops
 *         to identify unique characters and return them in an array.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class UniqueCharacters {

    // Method to find string length without using length()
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

    // Method to find unique characters using nested loops
    static char[] findUniqueCharacters(String text) {

        int length = findLength(text);

        char[] unique = new char[length];
        int count = 0;

        for (int i = 0; i < length; i++) {

            char current = text.charAt(i);
            boolean isUnique = true;

            // Compare the current character with previous characters
            for (int j = 0; j < i; j++) {
                if (text.charAt(j) == current) {
                    isUnique = false;
                    break;
                }
            }

            // Store the character only if it has not appeared before
            if (isUnique) {
                unique[count] = current;
                count++;
            }
        }

        // Create an array containing only the unique characters
        char[] result = new char[count];

        for (int i = 0; i < count; i++) {
            result[i] = unique[i];
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        char[] result = findUniqueCharacters(text);

        // Display all unique characters
        System.out.print("Unique Characters: ");

        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }

        sc.close();
    }
}