package javaString.Level_3;

import java.util.Scanner;

/*
 * Question 6 - Nested Character Frequency
 * Input: A string
 * Output: Characters and their frequencies using nested loops
 * Hint => Convert the string into a character array, use nested loops
 *         to count duplicates and store the results in a String array.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class NestedCharacterFrequency {

    // Method to calculate character frequencies using nested loops
    static String[] findFrequency(String text) {

        char[] characters = text.toCharArray();
        int[] frequency = new int[characters.length];

        // Initialize each character's frequency and check duplicates
        for (int i = 0; i < characters.length; i++) {

            if (characters[i] != '\0') {

                frequency[i] = 1;

                for (int j = i + 1; j < characters.length; j++) {

                    if (characters[i] == characters[j]) {
                        frequency[i]++;
                        characters[j] = '\0';
                    }
                }
            }
        }

        int count = 0;

        // Count the number of distinct characters
        for (int i = 0; i < characters.length; i++) {
            if (characters[i] != '\0') {
                count++;
            }
        }

        String[] result = new String[count];
        int index = 0;

        // Store each character and its frequency in the result array
        for (int i = 0; i < characters.length; i++) {

            if (characters[i] != '\0') {
                result[index] = characters[i] + " : " + frequency[i];
                index++;
            }
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        String[] result = findFrequency(text);

        // Display the frequency of every distinct character
        System.out.println("\nCharacter Frequencies:");

        for (int i = 0; i < result.length; i++) {
            System.out.println(result[i]);
        }

        sc.close();
    }
}