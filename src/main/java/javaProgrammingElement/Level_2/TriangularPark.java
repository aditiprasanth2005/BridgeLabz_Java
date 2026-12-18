
package javaProgrammingElement.Level_2;

/*
 * Question 9 - Write a program to calculate the perimeter
 * of a triangular park and the number of rounds required
 * to cover a given distance.
 *
 * Input: Three sides of the triangular park in metres
 *        and the distance to cover in kilometres.
 * Output: Perimeter and number of rounds.
 * Hint => Perimeter = s1 + s2 + s3.
 *         Convert kilometres into metres.
 *         Number of rounds = Distance / Perimeter.
 *
 * Author: Aditi Prasanth
 * Date: 18/12/2026
 */

import java.util.Scanner;

public class TriangularPark {
    public static void main(String[] args) {

        // Create a Scanner object to accept user input.
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter the first side of the triangular park.
        System.out.println("Enter side 1 distance in meters :");

        // Store the first side distance in metres.
        double s1 = sc.nextDouble();

        // Ask the user to enter the second side of the triangular park.
        System.out.println("Enter side 2 distance in meters :");

        // Store the second side distance in metres.
        double s2 = sc.nextDouble();

        // Ask the user to enter the third side of the triangular park.
        System.out.println("Enter side 3 distance in meters :");

        // Store the third side distance in metres.
        double s3 = sc.nextDouble();

        // Calculate the perimeter by adding all three sides.
        double perimeter = s1 + s2 + s3;

        // Ask the user to enter the distance to cover in kilometres.
        System.out.println("Enter how much km to cover :");

        // Store the distance entered by the user in kilometres.
        double km = sc.nextDouble();

        // Convert the distance from kilometres into metres.
        double m = km * 1000;

        // Calculate the number of rounds required to cover the distance.
        double noOfRounds = m / perimeter;

        // Display the perimeter of the triangular park.
        System.out.println("Perimeter :" + perimeter + "m");

        // Display the number of rounds required.
        System.out.println("Number of Rounds :" + noOfRounds);

        // Close the Scanner object.
        sc.close();
    }
}
