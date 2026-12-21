package javaMethods.Level_3;

import java.util.Scanner;

/*
 * Question 8 - Calendar Display
 * Input: Month and year
 * Output: Calendar of the given month
 * Hint => Use Gregorian calendar algorithm.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class CalendarDisplay {

    static String getMonthName(int month) {

        String[] months = {
                "January", "February", "March", "April",
                "May", "June", "July", "August",
                "September", "October", "November", "December"
        };

        return months[month - 1];
    }

    static boolean isLeapYear(int year) {

        return year % 400 == 0 ||
                (year % 4 == 0 && year % 100 != 0);
    }

    static int getDays(int month, int year) {

        int[] days = {
                31, 28, 31, 30, 31, 30,
                31, 31, 30, 31, 30, 31
        };

        if (month == 2 && isLeapYear(year)) {
            return 29;
        }

        return days[month - 1];
    }

    static int getFirstDay(int month, int year) {

        int y = year - (14 - month) / 12;

        int x = y + y / 4 - y / 100 + y / 400;

        int m = month + 12 * ((14 - month) / 12) - 2;

        return (1 + x + (31 * m) / 12) % 7;
    }

    static void displayCalendar(int month, int year) {

        int firstDay = getFirstDay(month, year);
        int days = getDays(month, year);

        System.out.println("\n" + getMonthName(month) + " " + year);
        System.out.println("Sun Mon Tue Wed Thu Fri Sat");

        // Print spaces before the first day
        for (int i = 0; i < firstDay; i++) {
            System.out.print("    ");
        }

        // Display dates
        for (int day = 1; day <= days; day++) {

            System.out.printf("%3d ", day);

            if ((day + firstDay) % 7 == 0) {
                System.out.println();
            }
        }

        System.out.println();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter month (1-12): ");
        int month = sc.nextInt();

        System.out.print("Enter year: ");
        int year = sc.nextInt();

        if (month >= 1 && month <= 12 && year > 0) {
            displayCalendar(month, year);
        } else {
            System.out.println("Invalid input.");
        }

        sc.close();
    }
}