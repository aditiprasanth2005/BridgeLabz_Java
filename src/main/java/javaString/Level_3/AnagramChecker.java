package javaString.Level_3;

import java.util.Scanner;

/*
 * Question 8 - Anagram Checker
 * Input: Two strings
 * Output: Check whether the two strings are anagrams
 * Hint => Compare string lengths, calculate character frequencies
 *         using arrays and compare the frequency arrays.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class AnagramChecker {

    // Method to check whether two strings are anagrams
    static boolean checkAnagram(String first, String second) {

        if (first.length() != second.length()) {
            return false;
        }

        int[] frequencyFirst = new int[256];
        int[] frequencySecond = new int[256];

        // Count character frequencies in the first string
        for (int i = 0; i < first.length(); i++) {
            frequencyFirst[first.charAt(i)]++;
        }

        // Count character frequencies in the second string
        for (int i = 0; i < second.length(); i++) {
            frequencySecond[second.charAt(i)]++;
        }

        // Compare frequencies of all ASCII characters
        for (int i = 0; i < 256; i++) {
            if (frequencyFirst[i] != frequencySecond[i]) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first string: ");
        String first = sc.nextLine();

        System.out.print("Enter second string: ");
        String second = sc.nextLine();

        // Display whether the two strings are anagrams
        if (checkAnagram(first, second)) {
            System.out.println("The strings are Anagrams.");
        } else {
            System.out.println("The strings are not Anagrams.");
        }

        sc.close();
    }
}