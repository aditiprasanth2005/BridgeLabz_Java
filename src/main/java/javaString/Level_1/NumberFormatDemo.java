package javaString.Level_1;

import java.util.Scanner;

/*
 * Question 7 - NumberFormatException
 * Input: A string
 * Output: Demonstrate invalid number conversion
 * Hint => Use Integer.parseInt().
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class NumberFormatDemo {

    static void generateException(String text) {
        int number = Integer.parseInt(text);
        System.out.println(number);
    }

    static void handleException(String text) {

        try {
            int number = Integer.parseInt(text);
            System.out.println("Number: " + number);
        } catch (NumberFormatException e) {
            System.out.println("NumberFormatException handled.");
        } catch (RuntimeException e) {
            System.out.println("Runtime exception handled.");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter text: ");
        String text = sc.nextLine();

        // Use non-numeric input to demonstrate the exception.
        handleException(text);

        sc.close();
    }
}