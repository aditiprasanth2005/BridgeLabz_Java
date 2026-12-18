package javaProgrammingElement.Level_1;
/* Question 4 - Write a program to calculate the profit or loss in amount
and percentage based on the cost price of ₹129 and selling price of ₹191.
- Input: None
- Output:
  - The Cost Price is INR ___ and Selling Price is INR ___
  - The Profit is INR ___ and the Profit Percentage is ___
 * Hint: profit = sellingPrice - costPrice
         profitPercentage = (profit/costPrice)*100
 * Author: Aditi Prasanth
 * Date: 18/12/2026
 */
public class ProfitCalculator {
    public static void main (String[] args){
        //declare and initialize Cost Price
        double costPrice = 129;
        // declare and initialize Selling Price
        double sellingPrice = 191;
        // Calculate Profit
        double profit = sellingPrice - costPrice;
        // Calculate Profit Percentage
        double profitPercentage = (profit/costPrice)*100;
        // Display statements
        System.out.println("The Cost Price is INR " + costPrice + " and Selling Price is INR " + sellingPrice);
        System.out.println("The Profit is INR " + profit + " and the Profit Percentage is " + profitPercentage);
    }
}
