
package javaArray.Level_1;

/*
 * Question 6 - Find the mean height of 11 football players.
 * Input: Heights of 11 players.
 * Output: Mean height of the team.
 * Hint => Mean = Sum of heights / Number of players.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class MeanHeight {
    public static void main(String[] args) {

        // Create a Scanner object.
        Scanner input = new Scanner(System.in);

        // Create an array to store heights of 11 players.
        double[] heights = new double[11];

        // Initialize the sum of heights.
        double sum = 0.0;

        // Get the height of each player.
        for (int i = 0; i < heights.length; i++) {
            System.out.print("Enter height of player " + (i + 1) + ": ");
            heights[i] = input.nextDouble();

            // Add the height to the sum.
            sum = sum + heights[i];
        }

        // Calculate the mean height.
        double mean = sum / heights.length;

        // Display the mean height.
        System.out.println("Mean height of the team: " + mean);

        // Close the Scanner.
        input.close();
    }
}
