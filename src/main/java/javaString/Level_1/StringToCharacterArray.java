package javaString.Level_1;

import java.util.Scanner;

/*
 * Question 3 - String to Character Array
 * Input: A string
 * Output: Character array using user-defined and built-in methods
 * Hint => Create a character array without using toCharArray()
 *         and compare it with the built-in toCharArray() method.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class StringToCharacterArray {

    // Method to convert a string into a character array
    static char[] convertToCharArray(String text) {

        char[] characters = new char[text.length()];

        for (int i = 0; i < text.length(); i++) {
            characters[i] = text.charAt(i);
        }

        return characters;
    }

    // Method to compare two character arrays
    static boolean compareArrays(char[] first, char[] second) {

        if (first.length != second.length) {
            return false;
        }

        for (int i = 0; i < first.length; i++) {
            if (first[i] != second[i]) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.next();

        // Convert the string using both approaches
        char[] userArray = convertToCharArray(text);
        char[] builtInArray = text.toCharArray();

        System.out.print("User Defined Array: ");

        for (int i = 0; i < userArray.length; i++) {
            System.out.print(userArray[i] + " ");
        }

        System.out.print("\nBuilt-in Array: ");

        for (int i = 0; i < builtInArray.length; i++) {
            System.out.print(builtInArray[i] + " ");
        }

        System.out.println("\nArrays Match: "
                + compareArrays(userArray, builtInArray));

        sc.close();
    }
}