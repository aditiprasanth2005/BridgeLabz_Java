package javaMethods.Level_3;

/*
 * Question 2 - Number Checker
 * Input: An integer number
 * Output: Duck number, Armstrong number, largest, second largest,
 *         smallest and second smallest digits
 * Hint => Use static methods to count digits, store digits in an array
 *         and perform the required checks.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class NumberCheckerBasic {

    // Method to count the number of digits
    static int countDigits(int number) {

        int count = 0;

        while (number > 0) {
            count++;
            number /= 10;
        }

        return count;
    }

    // Method to store individual digits in an array
    static int[] getDigits(int number, int count) {

        int[] digits = new int[count];

        for (int i = count - 1; i >= 0; i--) {
            digits[i] = number % 10;
            number /= 10;
        }

        return digits;
    }

    // Method to check whether the number is a Duck number
    static boolean isDuck(int[] digits) {

        for (int i = 0; i < digits.length; i++) {
            if (digits[i] != 0) {
                return true;
            }
        }

        return false;
    }

    // Method to check whether the number is an Armstrong number
    static boolean isArmstrong(int number, int[] digits) {

        int sum = 0;
        int power = digits.length;

        for (int i = 0; i < digits.length; i++) {
            sum += Math.pow(digits[i], power);
        }

        return sum == number;
    }

    // Method to find the largest and second largest digits
    static int[] findLargestDigits(int[] digits) {

        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int i = 0; i < digits.length; i++) {

            if (digits[i] > largest) {
                secondLargest = largest;
                largest = digits[i];
            } else if (digits[i] > secondLargest && digits[i] != largest) {
                secondLargest = digits[i];
            }
        }

        return new int[]{largest, secondLargest};
    }

    // Method to find the smallest and second smallest digits
    static int[] findSmallestDigits(int[] digits) {

        int smallest = Integer.MAX_VALUE;
        int secondSmallest = Integer.MAX_VALUE;

        for (int i = 0; i < digits.length; i++) {

            if (digits[i] < smallest) {
                secondSmallest = smallest;
                smallest = digits[i];
            } else if (digits[i] < secondSmallest && digits[i] != smallest) {
                secondSmallest = digits[i];
            }
        }

        return new int[]{smallest, secondSmallest};
    }

    public static void main(String[] args) {

        int number = 153;

        int count = countDigits(number);
        int[] digits = getDigits(number, count);

        int[] largest = findLargestDigits(digits);
        int[] smallest = findSmallestDigits(digits);

        System.out.println("Number: " + number);
        System.out.println("Duck Number: " + isDuck(digits));
        System.out.println("Armstrong Number: " + isArmstrong(number, digits));

        System.out.println("Largest Digit: " + largest[0]);
        System.out.println("Second Largest Digit: " + largest[1]);

        System.out.println("Smallest Digit: " + smallest[0]);
        System.out.println("Second Smallest Digit: " + smallest[1]);
    }
}