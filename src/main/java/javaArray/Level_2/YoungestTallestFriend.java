
package javaArray.Level_2;

/*
 * Question 2 - Find the youngest and tallest among three friends.
 * Input: Ages and heights of Amar, Akbar and Anthony.
 * Output: Youngest and tallest friend.
 * Hint => Store ages and heights in separate arrays.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class YoungestTallestFriend {
    public static void main(String[] args) {

        // Create a Scanner object.
        Scanner input = new Scanner(System.in);

        // Store the names of the friends.
        String[] names = {"Amar", "Akbar", "Anthony"};

        // Create arrays for ages and heights.
        int[] ages = new int[3];
        double[] heights = new double[3];

        // Get age and height of each friend.
        for (int i = 0; i < names.length; i++) {

            System.out.print("Enter age of " + names[i] + ": ");
            ages[i] = input.nextInt();

            System.out.print("Enter height of " + names[i] + " in cm: ");
            heights[i] = input.nextDouble();
        }

        // Assume the first friend is the youngest and tallest.
        int youngestIndex = 0;
        int tallestIndex = 0;

        // Compare ages and heights.
        for (int i = 1; i < names.length; i++) {

            // Find the youngest friend.
            if (ages[i] < ages[youngestIndex]) {
                youngestIndex = i;
            }

            // Find the tallest friend.
            if (heights[i] > heights[tallestIndex]) {
                tallestIndex = i;
            }
        }

        // Display the results.
        System.out.println("Youngest friend: " + names[youngestIndex]);
        System.out.println("Tallest friend: " + names[tallestIndex]);

        // Close the Scanner.
        input.close();
    }
}
