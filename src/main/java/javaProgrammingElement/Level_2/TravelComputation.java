
package javaProgrammingElement.Level_2;

/*
 * Question 8 - Write a program to calculate the total travel
 * distance and travel time through an intermediate city.
 *
 * Input: Name, starting city, intermediate city, destination city,
 *        distances and travel times for both journeys.
 * Output: Name, route, total distance and total travel time.
 * Hint => Add the distances and travel times of both journeys.
 *
 * Author: Aditi Prasanth
 * Date: 18/12/2026
 */

import java.util.Scanner;

public class TravelComputation {
    public static void main(String[] args){

        // Create a Scanner object to accept user input.
        Scanner sc = new Scanner(System.in);

        // Ask the user to enter their name.
        System.out.print("Name: ");

        // Store the name entered by the user.
        String name = sc.next();

        // Ask the user to enter the starting city.
        System.out.print("From City: ");

        // Store the starting city.
        String from = sc.next();

        // Ask the user to enter the intermediate city.
        System.out.print("Via City: ");

        // Store the intermediate city.
        String via = sc.next();

        // Ask the user to enter the destination city.
        System.out.print("To City: ");

        // Store the destination city.
        String to = sc.next();

        // Ask for the distance from the starting city to the intermediate city.
        System.out.print("Distance from " + from + " to " + via + " : ");

        // Store the distance of the first journey.
        double d1 = sc.nextDouble();

        // Ask for the distance from the intermediate city to the destination.
        System.out.print("Distance from " + via + " to " + to + " : ");

        // Store the distance of the second journey.
        double d2 = sc.nextDouble();

        // Ask for the travel time of the first journey.
        System.out.print("Travel time for first journey: ");

        // Store the travel time of the first journey.
        double t1 = sc.nextDouble();

        // Ask for the travel time of the second journey.
        System.out.print("Travel time for second journey: ");

        // Store the travel time of the second journey.
        double t2 = sc.nextDouble();

        // Display the name of the traveller.
        System.out.println("Name: " + name);

        // Display the complete travel route.
        System.out.println("Route: " + from + " -> " + via + " -> " + to );

        // Calculate the total distance of both journeys.
        double totalDistance = d1+d2;

        // Calculate the total travel time of both journeys.
        double totalTime = t1+t2;

        // Display the total travel distance in kilometres.
        System.out.println("Total Distance: " + totalDistance + " km");

        // Display the total travel time in hours.
        System.out.println("Total Travel Time: " + totalTime + " hours");

        // Close the Scanner object.
        sc.close();
    }
}
