package javaProgrammingElement.Level_1;
/* Question 3 - Create a program to convert a distance of 10.8 kilometres into miles.
- Input: None
- Output: The distance ___ km in miles is ___
 * Hint: Miles = Kilometres * 1.6
 * Author: Aditi Prasanth
 * Date: 18/12/2026
 */
public class KmToMiles {
    public static void main (String[] args){
        //declare and initialize the km
        double km = 10.8;
        //declare and initialize the miles and calculate the miles
        double miles = km * 1.6;
        //display the result
        System.out.print("The distance " + km + " km in miles is " + miles);
    }
}
