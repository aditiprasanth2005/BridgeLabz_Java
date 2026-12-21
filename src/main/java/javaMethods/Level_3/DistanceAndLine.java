package javaMethods.Level_3;

import java.util.Scanner;

/*
 * Question 9 - Distance and Equation of a Line
 * Input: Coordinates of two points (x1, y1) and (x2, y2)
 * Output: Euclidean distance, slope and y-intercept
 * Hint => Use Math.pow() and Math.sqrt() to calculate distance.
 *         Use slope and intercept formulas to find the line equation.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class DistanceAndLine {

    // Method to calculate Euclidean distance between two points
    static double findDistance(double x1, double y1, double x2, double y2) {

        double xDifference = x2 - x1;
        double yDifference = y2 - y1;

        return Math.sqrt(Math.pow(xDifference, 2) + Math.pow(yDifference, 2));
    }

    // Method to calculate slope and y-intercept
    static double[] findLineEquation(double x1, double y1, double x2, double y2) {

        double slope = (y2 - y1) / (x2 - x1);
        double intercept = y1 - slope * x1;

        return new double[]{slope, intercept};
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter x1: ");
        double x1 = sc.nextDouble();

        System.out.print("Enter y1: ");
        double y1 = sc.nextDouble();

        System.out.print("Enter x2: ");
        double x2 = sc.nextDouble();

        System.out.print("Enter y2: ");
        double y2 = sc.nextDouble();

        double distance = findDistance(x1, y1, x2, y2);

        System.out.println("\nEuclidean Distance: " + distance);

        // A vertical line has an undefined slope
        if (x1 == x2) {
            System.out.println("Equation of Line: x = " + x1);
        } else {

            double[] equation = findLineEquation(x1, y1, x2, y2);

            System.out.println("Slope: " + equation[0]);
            System.out.println("Y-Intercept: " + equation[1]);

            System.out.println("Equation: y = " + equation[0] + "x + " + equation[1]);
        }

        sc.close();
    }
}