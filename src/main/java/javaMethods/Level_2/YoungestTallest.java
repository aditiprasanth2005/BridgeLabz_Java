package javaMethods.Level_2;

import java.util.Scanner;

/*
 * Question 8 - Find Youngest and Tallest Person
 * Input: Ages and heights of Amar, Akbar and Anthony
 * Output: Youngest and tallest person's names
 * Hint => Store ages and heights in separate arrays.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class YoungestTallest {

    // Method to find the index of the youngest person
    static int findYoungest(int[] ages) {

        int youngestIndex = 0;

        for (int i = 1; i < ages.length; i++) {

            if (ages[i] < ages[youngestIndex]) {
                youngestIndex = i;
            }
        }

        return youngestIndex;
    }

    // Method to find the index of the tallest person
    static int findTallest(double[] heights) {

        int tallestIndex = 0;

        for (int i = 1; i < heights.length; i++) {

            if (heights[i] > heights[tallestIndex]) {
                tallestIndex = i;
            }
        }

        return tallestIndex;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] names = {"Amar", "Akbar", "Anthony"};

        int[] ages = new int[3];
        double[] heights = new double[3];

        // Accept age and height of each person
        for (int i = 0; i < 3; i++) {

            System.out.print("Enter age of " + names[i] + ": ");
            ages[i] = sc.nextInt();

            System.out.print("Enter height of " + names[i] + " in cm: ");
            heights[i] = sc.nextDouble();
        }

        // Find youngest and tallest
        int youngestIndex = findYoungest(ages);
        int tallestIndex = findTallest(heights);

        System.out.println("Youngest person: " + names[youngestIndex]);
        System.out.println("Tallest person: " + names[tallestIndex]);

        sc.close();
    }
}