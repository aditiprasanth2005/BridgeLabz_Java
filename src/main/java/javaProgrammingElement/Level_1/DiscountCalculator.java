package javaProgrammingElement.Level_1;
/* Question 6 - A university charges ₹1,25,000 as a course fee and offers a discount of 10%.
Calculate the discount amount and the final fee payable.
- Input: None
- Output:
  - The discount amount is INR ___
  - The final discounted fee is INR ___
 * Hint: discountAmount = (10 * courseFee)/100
         finalDiscounted = courseFee - discountAmount
 * Author: Aditi Prasanth
 * Date: 18/12/2026
 */
public class DiscountCalculator {
    public static void main(String[] args) {
        //declare and initialize course fee
        int courseFee = 125000;
        //declare, initialize discount percentage
        int discountPercentage = 10;
        //declare, initialize and calculate discount amount
        int discountAmount = (discountPercentage * courseFee)/100;
        //declare, initialize and calculate final discounted amount
        int finalDiscounted = courseFee - discountAmount;
        //display results
        System.out.println("The discount amount is INR " + discountAmount);
        System.out.println("The final discounted fee is INR " + finalDiscounted);
    }
}
