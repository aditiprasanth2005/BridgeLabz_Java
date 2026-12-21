package javaString.Level_1;

import java.util.Scanner;

/*
 * Question 3 - String to Character Array
 * Input: A string
 * Output: Character arrays using user method and toCharArray()
 * Hint => Use charAt() to extract characters.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class StringToCharacterArray {

    static char[] getCharacters(String text) {

        char[] characters = new char[text.length()];

        for (int i = 0; i < text.length(); i++) {
            characters[i] = text.charAt(i);
        }

        return characters;
    }

    static boolean compareArrays(char[] a, char[] b) {

        if (a.length != b.length) {
            return false;
        }

        for (int i = 0; i < a.length; i++) {
            if (a[i] != b[i]) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter text: ");
        String text = sc.next();

        char[] userArray = getCharacters(text);
        char[] builtInArray = text.toCharArray();

        System.out.println("Arrays Equal: " +
                compareArrays(userArray, builtInArray));

        sc.close();
    }
}