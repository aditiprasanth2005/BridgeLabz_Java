package javaProgrammingElement.Level_1;
/*Question 14 - Find the distance in yards and miles for the distance provided by the user in feet.
- Input: Distance in feet
- Output:
    - Distance in yards
    - Distance in miles
 * Hint: yards = distanceInFeet / 3
         miles = distanceInFeet / 5280
 * Author: Aditi Prasanth
 * Date: 18/12/2026
 */

import java.util.Scanner;

public class FeetConversion {
    public static void main(String[] args) {
        // create scanner object
        Scanner sc = new Scanner(System.in);
        // get distance in feet
        System.out.println("Enter distance in feet: ");
        double distanceInFeet = sc.nextDouble();
        // convert feet into yards
        double yards = distanceInFeet / 3;
        // convert feet into miles
        double miles = distanceInFeet / 5280;
        // display results
        System.out.println("Distance in yards: " + yards);
        System.out.println("Distance in miles: " + miles);
        sc.close();
    }
}
