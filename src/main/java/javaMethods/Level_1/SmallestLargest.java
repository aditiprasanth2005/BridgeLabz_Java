
package javaMethods.Level_1;

/*
 * Question 8 - Find smallest and largest of three numbers.
 * Input: Three integers.
 * Output: Smallest and largest numbers.
 * Hint => Return both results using an integer array.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class SmallestLargest {

    // Method to find smallest and largest numbers.
    public static int[] findSmallestAndLargest(int number1, int number2, int number3) {

        // Assume the first number is smallest and largest.
        int smallest = number1;
        int largest = number1;

        // Check the second number.
        if (number2 < smallest) {
            smallest = number2;
        }
        if (number2 > largest) {
            largest = number2;
        }

        // Check the third number.
        if (number3 < smallest) {
            smallest = number3;
        }
        if (number3 > largest) {
            largest = number3;
        }

        // Store both results in an array.
        int[] result = {smallest, largest};

        // Return the array.
        return result;
    }

    public static void main(String[] args) {

        // Create a Scanner object.
        Scanner input = new Scanner(System.in);

        // Get three numbers.
        System.out.print("Enter first number: ");
        int number1 = input.nextInt();

        System.out.print("Enter second number: ");
        int number2 = input.nextInt();

        System.out.print("Enter third number: ");
        int number3 = input.nextInt();

        // Call the method.
        int[] result = findSmallestAndLargest(number1, number2, number3);

        // Display the results.
        System.out.println("Smallest number: " + result[0]);
        System.out.println("Largest number: " + result[1]);

        // Close the Scanner.
        input.close();
    }
}
