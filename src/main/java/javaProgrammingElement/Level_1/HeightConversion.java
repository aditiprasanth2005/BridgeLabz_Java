package javaProgrammingElement.Level_1;
/*Question 10 - Write a program that takes your height in centimeters
and converts it into feet and inches.
- Input: Height in centimeters
- Output:
  - Height in feet
  - Remaining height in inches
 * Hint: totalInches = height / 2.54
         feet = totalInches / 12
         remainingInches = totalInches % 12
 * Author: Aditi Prasanth
 * Date: 18/12/2026
 */

import java.util.Scanner;

public class HeightConversion {
    public static void main(String[] args) {
        // create scanner object
        Scanner sc = new Scanner(System.in);
        // get height in centimeters
        System.out.println("Enter your height in centimeters: ");
        double height = sc.nextDouble();
        // convert height from centimeters to inches
        double totalInches = height / 2.54;
        // calculate feet
        int feet = (int) (totalInches / 12);
        // calculate remaining inches
        double remainingInches = totalInches % 12;
        // display results
        System.out.println("Your height in centimeters is " + height + ", which is " + feet + " feet and " + remainingInches + " inches.");
        sc.close();
    }
}
