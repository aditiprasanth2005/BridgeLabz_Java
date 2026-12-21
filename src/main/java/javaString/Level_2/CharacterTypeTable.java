package javaString.Level_2;

import java.util.Scanner;

/*
 * Question 6 - Character Type Table
 * Input: A string
 * Output: Each character with its type - Vowel, Consonant or Not a Letter
 * Hint => Use a method to identify character types and store the
 *         characters and their types in a 2D String array.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class CharacterTypeTable {

    // Method to identify character type
    static String checkCharacter(char ch) {

        if (ch >= 'A' && ch <= 'Z') {
            ch = (char) (ch + 32);
        }

        if (ch < 'a' || ch > 'z') {
            return "Not a Letter";
        }

        if (ch == 'a' || ch == 'e' || ch == 'i'
                || ch == 'o' || ch == 'u') {
            return "Vowel";
        }

        return "Consonant";
    }

    // Method to create a 2D array of characters and their types
    static String[][] createCharacterTable(String text) {

        String[][] table = new String[text.length()][2];

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            table[i][0] = String.valueOf(ch);
            table[i][1] = checkCharacter(ch);
        }

        return table;
    }

    // Method to display the character type table
    static void displayTable(String[][] table) {

        System.out.println("\nCharacter\tType");

        for (int i = 0; i < table.length; i++) {
            System.out.println(table[i][0] + "\t\t" + table[i][1]);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        String[][] table = createCharacterTable(text);

        // Display the character and its corresponding type
        displayTable(table);

        sc.close();
    }
}