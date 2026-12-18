package javaProgrammingElement.Level_1;
/*Question 16 - Find the maximum number of handshakes among N students.
- Input: Number of students
- Output: Maximum possible handshakes
 * Hint:handshakes = (n * (n - 1)) / 2
 * Author: Aditi Prasanth
 * Date: 18/12/2026
 */

import java.util.Scanner;

public class MaximumHandshakes {
    public static void main(String[] args) {
        // create scanner object
        Scanner sc = new Scanner(System.in);
        // get number of students
        System.out.println("Enter the number of students: ");
        int numberOfStudents = sc.nextInt();
        // calculate maximum number of handshakes
        int handshakes = (numberOfStudents * (numberOfStudents - 1)) / 2;
        // display result
        System.out.println("The maximum number of handshakes is " + handshakes);
        sc.close();
    }
}

