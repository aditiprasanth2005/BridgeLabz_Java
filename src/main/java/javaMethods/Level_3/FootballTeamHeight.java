package javaMethods.Level_3;

/*
 * Question 1 - Football Team Height Analysis
 * Input: Random heights of 11 football players between 150 cm and 250 cm
 * Output: Shortest, tallest and mean height of the players
 * Hint => Use an array and separate methods to calculate sum, mean, shortest and tallest height.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class FootballTeamHeight {

    // Method to generate random heights for 11 players
    static int[] generateHeights() {

        int[] heights = new int[11];

        for (int i = 0; i < 11; i++) {
            heights[i] = (int) (Math.random() * 101) + 150;
        }

        return heights;
    }

    // Method to calculate the sum of all heights
    static int findSum(int[] heights) {

        int sum = 0;

        for (int i = 0; i < heights.length; i++) {
            sum += heights[i];
        }

        return sum;
    }

    // Method to calculate the mean height
    static double findMean(int[] heights) {

        int sum = findSum(heights);

        return (double) sum / heights.length;
    }

    // Method to find the shortest height
    static int findShortest(int[] heights) {

        int shortest = heights[0];

        for (int i = 1; i < heights.length; i++) {
            if (heights[i] < shortest) {
                shortest = heights[i];
            }
        }

        return shortest;
    }

    // Method to find the tallest height
    static int findTallest(int[] heights) {

        int tallest = heights[0];

        for (int i = 1; i < heights.length; i++) {
            if (heights[i] > tallest) {
                tallest = heights[i];
            }
        }

        return tallest;
    }

    public static void main(String[] args) {

        int[] heights = generateHeights();

        // Display the heights of all 11 players
        System.out.println("Football Team Heights:");

        for (int i = 0; i < heights.length; i++) {
            System.out.println("Player " + (i + 1) + ": " + heights[i] + " cm");
        }

        // Calculate and display team statistics
        System.out.println("\nShortest Height: " + findShortest(heights) + " cm");
        System.out.println("Tallest Height: " + findTallest(heights) + " cm");
        System.out.println("Mean Height: " + findMean(heights) + " cm");
    }
}
