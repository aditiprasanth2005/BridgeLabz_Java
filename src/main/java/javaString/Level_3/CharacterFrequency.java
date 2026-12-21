package javaString.Level_3;

import java.util.Scanner;

/*
 * Question 4 - Character Frequency
 * Input: A string
 * Output: Each character and its frequency
 * Hint => Use an array of size 256 to store character frequencies.
 *         Return characters and frequencies in a 2D array.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class CharacterFrequency {

    // Method to find character frequencies using ASCII values
    static int[][] findFrequency(String text) {

        int[] frequency = new int[256];

        // Count the occurrences of every character
        for (int i = 0; i < text.length(); i++) {
            frequency[text.charAt(i)]++;
        }

        int count = 0;

        // Count the number of distinct characters
        for (int i = 0; i < 256; i++) {
            if (frequency[i] > 0) {
                count++;
            }
        }

        int[][] result = new int[count][2];
        int index = 0;

        // Store each character's ASCII value and its frequency
        for (int i = 0; i < 256; i++) {

            if (frequency[i] > 0) {
                result[index][0] = i;
                result[index][1] = frequency[i];
                index++;
            }
        }

        return result;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        int[][] result = findFrequency(text);

        // Display characters and their corresponding frequencies
        System.out.println("\nCharacter\tFrequency");

        for (int i = 0; i < result.length; i++) {

            char ch = (char) result[i][0];

            System.out.println(ch + "\t\t" + result[i][1]);
        }

        sc.close();
    }
}