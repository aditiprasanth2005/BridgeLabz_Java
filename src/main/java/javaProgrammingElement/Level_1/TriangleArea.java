package javaProgrammingElement.Level_1;
/*Question 12 - Calculate the area of a triangle
in square inches and square centimeters.
- Input: Base and height in inches
- Output:
    - Area in square inches
    - Area in square centimeters
 * Hint: areaInches = 0.5 * base * height
         areaCm = areaInches * 6.4516
 * Author: Aditi Prasanth
 * Date: 18/12/2026
 */

import java.util.Scanner;

public class TriangleArea {
    public static void main(String[] args) {
        // create scanner object
        Scanner sc = new Scanner(System.in);
        // get base of triangle
        System.out.println("Enter the base in inches: ");
        double base = sc.nextDouble();
        // get height of triangle
        System.out.println("Enter the height in inches: ");
        double height = sc.nextDouble();
        // calculate area in square inches
        double areaInches = 0.5 * base * height;
        // convert area into square centimeters
        double areaCm = areaInches * 6.4516;
        // display results
        System.out.println("Area in square inches: " + areaInches);
        System.out.println("Area in square centimeters: " + areaCm);
        sc.close();
    }
}

