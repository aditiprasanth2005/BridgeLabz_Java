package javaMethods.Level_2;

import java.util.Scanner;

/*
 * Question 11 - Quadratic Equation
 * Input: Coefficients a, b and c
 * Output: Roots of the quadratic equation
 * Hint => Use Math.pow() and Math.sqrt().
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class Quadratic {

    // Method to calculate the roots
    static double[] findRoots(double a, double b, double c) {

        // Check whether it is a quadratic equation
        if (a == 0) {
            return new double[0];
        }

        // Calculate discriminant
        double delta = Math.pow(b, 2) - (4 * a * c);

        // If discriminant is positive, there are two roots
        if (delta > 0) {

            double root1 = (-b + Math.sqrt(delta)) / (2 * a);
            double root2 = (-b - Math.sqrt(delta)) / (2 * a);

            return new double[]{root1, root2};
        }

        // If discriminant is zero, there is one root
        else if (delta == 0) {

            double root = -b / (2 * a);

            return new double[]{root};
        }

        // If discriminant is negative, there are no real roots
        else {
            return new double[0];
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Accept coefficients
        System.out.print("Enter a: ");
        double a = sc.nextDouble();

        System.out.print("Enter b: ");
        double b = sc.nextDouble();

        System.out.print("Enter c: ");
        double c = sc.nextDouble();

        // Call method to calculate roots
        double[] roots = findRoots(a, b, c);

        // Display roots
        if (roots.length == 2) {
            System.out.println("Root 1: " + roots[0]);
            System.out.println("Root 2: " + roots[1]);
        } else if (roots.length == 1) {
            System.out.println("Root: " + roots[0]);
        } else {
            System.out.println("No real roots.");
        }

        sc.close();
    }
}