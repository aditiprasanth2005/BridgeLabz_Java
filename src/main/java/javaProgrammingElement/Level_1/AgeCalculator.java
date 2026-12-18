package javaProgrammingElement.Level_1;
/* Question 1 - Find Harry's age if his birth year is 2000. Assume the current year is 2024.
- Input: None
- Output: Harry's age in 2024 is ___
 * Hint: Age = Current Year - Birth Year
 * Author: Aditi Prasanth
 * Date: 18/12/2026
 */
public class AgeCalculator {
    public static void main (String[] args){
        // Store Harry's birth year
        int birthYear = 2000;
        // Store the assumed current year
        int currentYear = 2024;
        // Calculate age by subtracting birth year from current year
        int age = currentYear - birthYear ;
        // Display the calculated age
        System.out.print("Harry's age in 2024 is " + age);
    }
}
