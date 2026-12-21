package javaString.Level_2;

import java.util.Scanner;

/*
 * Question 3 - Word Length Table
 * Input: A complete text
 * Output: Words and their corresponding lengths in a 2D array
 * Hint => Split using charAt(), find length without length()
 *         and store words with their lengths in a 2D array.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class WordLengthTable {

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

    // Method to split text into individual words
    static String[] splitWords(String text) {

        int length = findLength(text);
        int wordCount = 1;

        for (int i = 0; i < length; i++) {
            if (text.charAt(i) == ' ') {
                wordCount++;
            }
        }

        String[] words = new String[wordCount];
        int start = 0;
        int index = 0;

        // Extract words whenever a space or the end is reached
        for (int i = 0; i <= length; i++) {

            if (i == length || text.charAt(i) == ' ') {

                String word = "";

                for (int j = start; j < i; j++) {
                    word += text.charAt(j);
                }

                words[index++] = word;
                start = i + 1;
            }
        }

        return words;
    }

    // Method to store each word and its length in a 2D array
    static String[][] createWordTable(String[] words) {

        String[][] table = new String[words.length][2];

        for (int i = 0; i < words.length; i++) {
            table[i][0] = words[i];
            table[i][1] = String.valueOf(findLength(words[i]));
        }

        return table;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter complete text: ");
        String text = sc.nextLine();

        String[] words = splitWords(text);
        String[][] table = createWordTable(words);

        // Display the word and length table
        System.out.println("\nWord\t\tLength");

        for (int i = 0; i < table.length; i++) {

            int length = Integer.parseInt(table[i][1]);

            System.out.println(table[i][0] + "\t\t" + length);
        }

        sc.close();
    }
}