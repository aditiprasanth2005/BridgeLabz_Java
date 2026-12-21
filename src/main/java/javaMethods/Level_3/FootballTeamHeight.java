package javaMethods.Level_3;

/*
 * Question 1 - Football Team Height Analysis
 * Input: Random heights of 11 players
 * Output: Shortest, tallest and mean height
 * Hint => Use Math.random() and array methods.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class FootballTeamHeight {

    static int[] generateHeights() {

        int[] heights = new int[11];

        // Generate heights between 150 and 250 cm
        for (int i = 0; i < heights.length; i++) {
            heights[i] = (int) (Math.random() * 101) + 150;
        }

        return heights;
    }

    static int findSum(int[] heights) {

        int sum = 0;

        for (int i = 0; i < heights.length; i++) {
            sum += heights[i];
        }

        return sum;
    }

    static double findMean(int[] heights) {
        return (double) findSum(heights) / heights.length;
    }

    static int findShortest(int[] heights) {

        int shortest = heights[0];

        for (int i = 1; i < heights.length; i++) {
            if (heights[i] < shortest) {
                shortest = heights[i];
            }
        }

        return shortest;
    }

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

        System.out.println("Player Heights:");

        for (int i = 0; i < heights.length; i++) {
            System.out.println("Player " + (i + 1) + ": " + heights[i]);
        }

        System.out.println("Shortest Height: " + findShortest(heights));
        System.out.println("Tallest Height: " + findTallest(heights));
        System.out.println("Mean Height: " + findMean(heights));
    }
}