package javaProgrammingElement.Level_1;
/*Question 15 - Calculate the total purchase price using unit price and quantity.
- Input: Unit price and quantity
- Output: Total purchase price
 * Hint: totalPrice = unitPrice * quantity
 * Author: Aditi Prasanth
 * Date: 18/12/2026
 */

import java.util.Scanner;

public class UnitPriceCalculator {
    public static void main(String[] args) {
        // create scanner object
        Scanner sc = new Scanner(System.in);
        // get unit price
        System.out.println("Enter the unit price: ");
        double unitPrice = sc.nextDouble();
        // get quantity
        System.out.println("Enter the quantity: ");
        int quantity = sc.nextInt();
        // calculate total purchase price
        double totalPrice = unitPrice * quantity;
        // display result
        System.out.println("The total purchase price is INR " + totalPrice + " for quantity " + quantity + " and unit price INR " + unitPrice);
        sc.close();
    }
}
