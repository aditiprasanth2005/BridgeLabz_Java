package javaMethods.Level_3;

import java.util.Scanner;

/*
 * Question 10 - Collinear Points
 * Input: Coordinates of three points
 * Output: Collinearity using slope and area methods
 * Hint => Compare slopes and calculate triangle area.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class CollinearPoints {

    static boolean checkSlope(double x1, double y1,
                              double x2, double y2,
                              double x3, double y3) {

        double slopeAB = (y2 - y1) / (x2 - x1);
        double slopeBC = (y3 - y2) / (x3 - x2);
        double slopeAC = (y3 - y1) / (x3 - x1);

        return slopeAB == slopeBC && slopeBC == slopeAC;
    }

    static boolean checkArea(double x1, double y1,
                             double x2, double y2,
                             double x3, double y3) {

        double area = 0.5 * Math.abs(
                x1 * (y2 - y3) +
                        x2 * (y3 - y1) +
                        x3 * (y1 - y2)
        );

        return area == 0;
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

        System.out.println("Slope Method: " +
                checkSlope(x1, y1, x2, y2, x3, y3));

        System.out.println("Area Method: " +
                checkArea(x1, y1, x2, y2, x3, y3));

        sc.close();
    }
}