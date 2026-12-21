package javaMethods.Level_3;

import java.util.Scanner;

/*
 * Question 10 - Collinear Points
 * Input: Coordinates of three points A, B and C
 * Output: Check whether the three points are collinear using slope and area methods
 * Hint => Use slope formula and area of triangle formula.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class CollinearPoints {

    // Method to check collinearity using the slope formula
    static boolean checkUsingSlope(double x1, double y1,
                                   double x2, double y2,
                                   double x3, double y3) {

        double slopeAB = (y2 - y1) / (x2 - x1);
        double slopeAC = (y3 - y1) / (x3 - x1);

        // Compare slopes while handling vertical lines separately
        if (x1 == x2 && x1 == x3) {
            return true;
        }

        if (x1 == x2 || x1 == x3 || x2 == x3) {
            return false;
        }

        return slopeAB == slopeAC;
    }

    // Method to check collinearity using the area of triangle
    static boolean checkUsingArea(double x1, double y1,
                                  double x2, double y2,
                                  double x3, double y3) {

        double area = 0.5 * (x1 * (y2 - y3)
                + x2 * (y3 - y1)
                + x3 * (y1 - y2));

        return Math.abs(area) < 0.000001;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter coordinates of Point A:");
        double x1 = sc.nextDouble();
        double y1 = sc.nextDouble();

        System.out.println("Enter coordinates of Point B:");
        double x2 = sc.nextDouble();
        double y2 = sc.nextDouble();

        System.out.println("Enter coordinates of Point C:");
        double x3 = sc.nextDouble();
        double y3 = sc.nextDouble();

        boolean slopeResult = checkUsingSlope(x1, y1, x2, y2, x3, y3);
        boolean areaResult = checkUsingArea(x1, y1, x2, y2, x3, y3);

        System.out.println("\nUsing Slope Method: " + slopeResult);
        System.out.println("Using Area Method: " + areaResult);

        sc.close();
    }
}