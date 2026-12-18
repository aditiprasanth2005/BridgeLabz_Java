package javaProgrammingElement.Level_1;
/*Question 13 - Find the side of a square
using its perimeter.
- Input: Perimeter of the square
- Output: Length of one side
 * Hint:side = perimeter / 4
 * Author: Aditi Prasanth
 * Date: 18/12/2026
 */

import java.util.Scanner;

public class SquarePerimeter {
    public static void main(String[] args) {
        // create scanner object
        Scanner sc = new Scanner(System.in);
        // get perimeter from user
        System.out.println("Enter the perimeter of the square: ");
        double perimeter = sc.nextDouble();
        // calculate length of one side
        double side = perimeter / 4;
        // display result
        System.out.println("The length of the side is " + side + " whose perimeter is " + perimeter);
        sc.close();
    }
}
