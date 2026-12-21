package javaString.Level_3;

import java.util.Scanner;

/*
 * Question 9 - String Calendar
 * Input: Month and year
 * Output: Calendar for the given month and year
 * Hint => Use month and days arrays, leap year method and
 *         Gregorian calendar algorithm to calculate the first day.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class StringCalendar {

    // Method to get the name of the month
    static String getMonthName(int month) {

        String[] months = {"January", "February", "March", "April",
                "May", "June", "July", "August", "September",
                "October", "November", "December"};

        return months[month - 1];
    }

    // Method to check whether the given year is a leap year
    static boolean isLeapYear(int year) {

        return (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);
    }

    // Method to find the number of days in a month
    static int getDays(int month, int year) {

        int[] days = {31, 28, 31, 30, 31, 30,
                31, 31, 30, 31, 30, 31};

        if (month == 2 && isLeapYear(year)) {
            return 29;
        }

        return days[month - 1];
    }

    // Method to calculate the first day using Gregorian calendar algorithm
    static int getFirstDay(int month, int year) {

        int y0 = year - (14 - month) / 12;
        int x = y0 + y0 / 4 - y0 / 100 + y0 / 400;
        int m0 = month + 12 * ((14 - month) / 12) - 2;

        return (1 + x + 31 * m0 / 12) % 7;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter month (1-12): ");
        int month = sc.nextInt();

        System.out.print("Enter year: ");
        int year = sc.nextInt();

        if (month < 1 || month > 12 || year < 1) {
            System.out.println("Invalid month or year.");
            sc.close();
            return;
        }

        int firstDay = getFirstDay(month, year);
        int totalDays = getDays(month, year);

        System.out.println("\n       " + getMonthName(month) + " " + year);
        System.out.println("Sun Mon Tue Wed Thu Fri Sat");

        // Print blank spaces before the first day of the month
        for (int i = 0; i < firstDay; i++) {
            System.out.print("    ");
        }

        // Display all days with proper spacing and line breaks
        for (int day = 1; day <= totalDays; day++) {

            System.out.printf("%3d ", day);

            if ((day + firstDay) % 7 == 0) {
                System.out.println();
            }
        }

        sc.close();
    }
}