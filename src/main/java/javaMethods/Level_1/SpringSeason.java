
package javaMethods.Level_1;

/*
 * Question 6 - Check whether a date belongs to Spring Season.
 * Input: Month and day through command-line arguments.
 * Output: Spring Season or Not a Spring Season.
 * Hint => Spring Season is from March 20 to June 20.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class SpringSeason {

    // Method to check whether the date is in Spring Season.
    public static boolean isSpringSeason(int month, int day) {

        // Check dates from March 20 to June 20.
        if (month == 3 && day >= 20) {
            return true;
        } else if (month == 4 || month == 5) {
            return true;
        } else if (month == 6 && day <= 20) {
            return true;
        }

        // Return false for all other dates.
        return false;
    }

    public static void main(String[] args) {

        // Check whether two command-line arguments are provided.
        if (args.length != 2) {
            System.out.println("Enter month and day as command-line arguments.");
            return;
        }

        // Convert command-line arguments into integers.
        int month = Integer.parseInt(args[0]);
        int day = Integer.parseInt(args[1]);

        // Call the method.
        boolean result = isSpringSeason(month, day);

        // Display the result.
        if (result) {
            System.out.println("Its a Spring Season");
        } else {
            System.out.println("Not a Spring Season");
        }
    }
}
