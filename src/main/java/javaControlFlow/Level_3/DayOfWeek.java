
package javaControlFlow.Level_3;

/*
 * Question 5 - Find the day of the week for a given date.
 * Input: Month, day and year through command-line arguments.
 * Output: 0 for Sunday, 1 for Monday, up to 6 for Saturday.
 * Hint => Use the Gregorian calendar formula provided in the question.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class DayOfWeek {
    public static void main(String[] args) {

        // Check whether exactly three command-line arguments are provided.
        if (args.length != 3) {
            System.out.println("Please provide month, day and year.");
            return;
        }

        // Convert command-line arguments from String to integer.
        int month = Integer.parseInt(args[0]);
        int day = Integer.parseInt(args[1]);
        int year = Integer.parseInt(args[2]);

        // Validate the basic month and day ranges.
        if (month < 1 || month > 12 || day < 1 || day > 31 || year < 1582) {
            System.out.println("Invalid date.");
            return;
        }

        // Calculate the adjusted year.
        int y0 = year - (14 - month) / 12;

        // Calculate the year-related value.
        int x = y0 + y0 / 4 - y0 / 100 + y0 / 400;

        // Calculate the adjusted month.
        int m0 = month + 12 * ((14 - month) / 12) - 2;

        // Calculate the day of the week.
        int d0 = (day + x + (31 * m0) / 12) % 7;

        // Display the calculated weekday number.
        System.out.println("Day of the week: " + d0);

        // Display the weekday name.
        String[] days = {
                "Sunday", "Monday", "Tuesday", "Wednesday",
                "Thursday", "Friday", "Saturday"
        };

        System.out.println("Day: " + days[d0]);
    }
}
