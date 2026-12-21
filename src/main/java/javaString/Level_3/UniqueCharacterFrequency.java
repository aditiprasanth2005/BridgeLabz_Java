package javaString.Level_3;

import java.util.Scanner;

/*
 * Question 5 - Unique Character Frequency
 * Input: A string
 * Output: Unique characters and their frequencies
 * Hint => Find unique characters using nested loops, calculate
 *         their frequencies using an ASCII frequency array.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class UniqueCharacterFrequency {

    // Method to find unique characters using nested loops
    static char[] findUniqueCharacters(String text) {

        char[] unique = new char[text.length()];
        int count = 0;

        for (int i = 0; i < text.length(); i++) {

            char current = text.charAt(i);
            boolean found = false;

            // Check whether the character has already been stored
            for (int j = 0; j < count; j++) {
                if (unique[j] == current) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                unique[count] = current;
                count++;
            }
        }

        char[] result = new char[count];

        for (int i = 0; i < count; i++) {
            result[i] = unique[i];
        }

        return result;
    }

    // Method to calculate frequency of unique characters
    static String[][] findFrequency(String text) {

        int[] frequency = new int[256];

        // Count the frequency of each character
        for (int i = 0; i < text.length(); i++) {
            frequency[text.charAt(i)]++;
        }

        char[] unique = findUniqueCharacters(text);

        String[][] result = new String[unique.length][2];

        // Store each unique character and its frequency
        for (int i = 0; i < unique.length; i++) {

            result[i][0] = String.valueOf(unique[i]);
            result[i][1] = String.valueOf(frequency[unique[i]]);
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        String[][] result = findFrequency(text);

        // Display unique characters and their frequencies
        System.out.println("\nCharacter\tFrequency");

        for (int i = 0; i < result.length; i++) {
            System.out.println(result[i][0] + "\t\t" + result[i][1]);
        }

        sc.close();
    }
}