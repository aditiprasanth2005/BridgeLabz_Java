package javaProgrammingElement.Level_1;
/* Question 9 - Write a program similar to Problem 6, but take the student's course fee and university discount percentage as input from the user.
- Input: Course fee, discount percentage
- Output:
  - The discount amount is INR ___
  - The final discounted fee is INR ___
 * Hint: discountAmount = ( discountPercentage * courseFee)/100
         finalDiscounted = courseFee - discountAmount
 * Author: Aditi Prasanth
 * Date: 18/12/2026
 */
import java.util.Scanner;

public class DiscountCalculatorInput {
    public static void main(String[] args) {
        //create scanner object
        Scanner sc = new Scanner(System.in);
        //declare course fee and get user value
        System.out.println("Enter the course fee : ");
        double courseFee = sc.nextDouble();
        //declare discount percentage and get user value
        System.out.println("Enter the discount percentage : ");
        double discountPercentage = sc.nextDouble();
        //declare, initialize and calculate discount amount
        double discountAmount = (discountPercentage * courseFee)/100;
        //declare, initialize and calculate final discounted amount
        double finalDiscounted = courseFee - discountAmount;
        //display results
        System.out.println("The discount amount is INR " + discountAmount);
        System.out.println("The final discounted fee is INR " + finalDiscounted);
        sc.close();
    }
}
