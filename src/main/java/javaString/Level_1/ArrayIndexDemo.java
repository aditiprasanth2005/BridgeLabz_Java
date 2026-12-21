package javaString.Level_1;

import java.util.Scanner;

/*
 * Question 8 - ArrayIndexOutOfBoundsException
 * Input: Names of students
 * Output: Demonstrate invalid array index
 * Hint => Access an index beyond the array size.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class ArrayIndexDemo {

    static void generateException(String[] names) {
        System.out.println(names[names.length]);
    }

    static void handleException(String[] names) {

        try {
            System.out.println(names[names.length]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index exception handled.");
        } catch (RuntimeException e) {
            System.out.println("Runtime exception handled.");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] names = new String[3];

        for (int i = 0; i < names.length; i++) {
            System.out.print("Enter name: ");
            names[i] = sc.nextLine();
        }

        // Call generateException() separately to observe the exception.
        handleException(names);

        sc.close();
    }
}