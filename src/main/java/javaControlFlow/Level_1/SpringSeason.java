
package javaControlFlow.Level_1;

/*
 * Question 7 - Check whether a given date falls within the spring season.
 *
 * Input: Month and date entered by the user.
 * Output: Display whether the given date falls within the spring season.
 *
 * Hint => Use Boolean expressions and logical operators (&& and ||)
 * to check whether the month and date fall within the spring season.
 *
 * Author: Aditi Prasanth
 * Date: 19/12/2026
 */

import java.util.Scanner;

public class SpringSeason {
    public static void main(String[] args) {

        // Create a Scanner object to accept user input.
        Scanner sc = new Scanner(System.in);

        // Prompt the user to enter the month.
        System.out.print("please enter the month :");

        // Read the month entered by the user.
        int month = sc.nextInt();

        // Prompt the user to enter the date.
        System.out.print("please enter the date :");

        // Read the date entered by the user.
        int date = sc.nextInt();

        // Check whether the given month and date fall within the spring season.
        boolean isSpring = (month == 3 && date >= 20 && date <= 31) ||
                (month == 4 && date >= 1 && date <= 30) ||
                (month == 5 && date >= 1 && date <= 31) ||
                (month == 6 && date >= 1 && date <= 20);

        // Check whether the date falls within the spring season.
        if (isSpring) {

            // Display the message if the date is in spring.
            System.out.println("Its a spring season");

        } else {

            // Display the message if the date is not in spring.
            System.out.println("Not a spring season");
        }

        // Close the Scanner object.
        sc.close();
    }
}

/*
 * Alternative approach using nested if-else statements:
 *
 * if (month == 3) {
 *     if (date >= 20 && date <= 31) {
 *         System.out.print("this date is in spring !");
 *     } else {
 *         System.out.print("this date is not in spring !");
 *     }
 * } else if (month == 4 || month == 5) {
 *     if (date >= 1 && date <= 31) {
 *         System.out.print("this date is in spring !");
 *     }
 * } else if (month == 6) {
 *     if (date >= 1 && date <= 20) {
 *         System.out.print("this date is in spring !");
 *     } else {
 *         System.out.print("this date is not in spring !");
 *     }
 * } else {
 *     System.out.print("this date is not in spring !");
 * }
 */
