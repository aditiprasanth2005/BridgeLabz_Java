package javaProgrammingElement.Level_1;
/* Question 8 - Create a program to convert a distance in kilometres into miles.
Take the distance as input from the user using the Scanner class.
- Input: Distance in kilometres
- Output: The total miles is ___ mile for the given ___ km
 * Hint: Miles = Kilometres / 1.6
 * Author: Aditi Prasanth
 * Date: 18/12/2026
 */
import java.util.Scanner;

public class KmToMilesInput {
    public static void main (String[] args){
        //create scanner object
        Scanner sc = new Scanner(System.in);
        //declare km and get user value
        System.out.print("Enter the km : ");
        double km = sc.nextDouble();
        //declare and initialize the miles and calculate the miles
        double miles = km / 1.6;
        //display the result
        System.out.print("The total miles is " + miles + " mile for the given " + km);
        sc.close();
    }
}