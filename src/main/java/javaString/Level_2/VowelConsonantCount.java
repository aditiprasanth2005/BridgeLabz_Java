package javaString.Level_2;

import java.util.Scanner;

/*
 * Question 5 - Vowel and Consonant Count
 * Input: A string
 * Output: Count of vowels and consonants
 * Hint => Convert uppercase characters into lowercase using ASCII values.
 *         Identify vowels, consonants and non-letter characters.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class VowelConsonantCount {

    // Method to identify whether a character is a vowel, consonant or non-letter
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

    // Method to count vowels and consonants using charAt()
    static int[] countVowelsConsonants(String text) {

        int vowels = 0;
        int consonants = 0;

        for (int i = 0; i < text.length(); i++) {

            String result = checkCharacter(text.charAt(i));

            if (result.equals("Vowel")) {
                vowels++;
            } else if (result.equals("Consonant")) {
                consonants++;
            }
        }

        return new int[]{vowels, consonants};
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        int[] result = countVowelsConsonants(text);

        // Display the total vowel and consonant counts
        System.out.println("Vowels: " + result[0]);
        System.out.println("Consonants: " + result[1]);

        sc.close();
    }
}