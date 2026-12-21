package javaMethods.Level_2;

/*
 * Question 3 - Check whether a year is a leap year.
 * Input: A year.
 * Output: Leap year or not.
 * Hint => Divisible by 4 and not 100, or divisible by 400.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class LeapYearMethod {

    // Method to check leap year.
    public static boolean isLeapYear(int year) {

        if (year < 1582) {
            return false;
        }

        return (year % 4 == 0 && year % 100 != 0)
                || year % 400 == 0;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter year: ");
        int year = input.nextInt();

        if (isLeapYear(year)) {
            System.out.println(year + " is a Leap Year.");
        } else {
            System.out.println(year + " is not a Leap Year.");
        }

        input.close();
    }
}