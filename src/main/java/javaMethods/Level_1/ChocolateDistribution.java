
package javaMethods.Level_1;

/*
 * Question 10 - Divide chocolates equally among children.
 * Input: Number of chocolates and number of children.
 * Output: Chocolates per child and remaining chocolates.
 * Hint => Use quotient and remainder calculations in a method.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

import java.util.Scanner;

public class ChocolateDistribution {

    // Method to calculate chocolates per child and remaining chocolates.
    public static int[] findRemainderAndQuotient(int chocolates, int children) {

        // Calculate chocolates each child receives.
        int chocolatesPerChild = chocolates / children;

        // Calculate remaining chocolates.
        int remainingChocolates = chocolates % children;

        // Store both results in an array.
        int[] result = {chocolatesPerChild, remainingChocolates};

        // Return the array.
        return result;
    }

    public static void main(String[] args) {

        // Create a Scanner object.
        Scanner input = new Scanner(System.in);

        // Get number of chocolates.
        System.out.print("Enter number of chocolates: ");
        int chocolates = input.nextInt();

        // Get number of children.
        System.out.print("Enter number of children: ");
        int children = input.nextInt();

        // Validate inputs.
        if (chocolates < 0 || children <= 0) {
            System.out.println("Invalid input.");
        } else {

            // Call the method.
            int[] result = findRemainderAndQuotient(chocolates, children);

            // Display the results.
            System.out.println("Chocolates per child: " + result[0]);
            System.out.println("Remaining chocolates: " + result[1]);
        }

        // Close the Scanner.
        input.close();
    }
}
