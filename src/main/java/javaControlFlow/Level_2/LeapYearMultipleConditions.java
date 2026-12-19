package javaControlFlow.Level_2;

import java.util.Scanner;

public class LeapYearMultipleConditions {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Input : ");
        int year = sc.nextInt();
        if (year % 400 == 0) {
            System.out.println("Its a leap year !");
        } else if (year % 100 == 0) {
            System.out.println("Its not a leap year !");
        } else if (year % 4 == 0) {
            System.out.println("Its a leap year !");
        } else {
            System.out.println("Its not a leap year !");
        }
        sc.close();
    }
}
