package javaString.Level_2;

import java.util.Scanner;

/*
 * Question 4 - Shortest and Longest Word
 * Input: A complete text
 * Output: Shortest and longest words in the text
 * Hint => Split using charAt(), create a 2D word-length array
 *         and find the shortest and longest word indexes.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class ShortestLongestWord {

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

    // Method to create a table containing words and their lengths
    static String[][] createWordTable(String[] words) {

        String[][] table = new String[words.length][2];

        for (int i = 0; i < words.length; i++) {
            table[i][0] = words[i];
            table[i][1] = String.valueOf(findLength(words[i]));
        }

        return table;
    }

    // Method to find indexes of shortest and longest words
    static int[] findShortestLongest(String[][] table) {

        int shortest = 0;
        int longest = 0;

        for (int i = 1; i < table.length; i++) {

            int currentLength = Integer.parseInt(table[i][1]);
            int shortestLength = Integer.parseInt(table[shortest][1]);
            int longestLength = Integer.parseInt(table[longest][1]);

            if (currentLength < shortestLength) {
                shortest = i;
            }

            if (currentLength > longestLength) {
                longest = i;
            }
        }

        return new int[]{shortest, longest};
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter complete text: ");
        String text = sc.nextLine();

        String[] words = splitWords(text);
        String[][] table = createWordTable(words);

        int[] indexes = findShortestLongest(table);

        // Display the shortest and longest words
        System.out.println("Shortest Word: " + table[indexes[0]][0]);
        System.out.println("Longest Word: " + table[indexes[1]][0]);

        sc.close();
    }
}