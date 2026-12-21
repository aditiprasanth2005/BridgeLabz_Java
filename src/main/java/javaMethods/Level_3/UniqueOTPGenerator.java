package javaMethods.Level_3;

/*
 * Question 7 - Unique OTP Generator
 * Input: Generate 10 OTP numbers
 * Output: 10 unique six-digit OTP numbers
 * Hint => Generate OTP using Math.random(), store them in an array
 *         and check whether each generated OTP is unique.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class UniqueOTPGenerator {

    // Method to generate a random six-digit OTP
    static int generateOTP() {

        return (int) (Math.random() * 900000) + 100000;
    }

    // Method to check whether the generated OTP is unique
    static boolean isUnique(int[] otps, int currentIndex, int otp) {

        for (int i = 0; i < currentIndex; i++) {

            if (otps[i] == otp) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        int[] otps = new int[10];

        // Generate 10 unique OTPs and store them in the array
        for (int i = 0; i < otps.length; i++) {

            int otp = generateOTP();

            while (!isUnique(otps, i, otp)) {
                otp = generateOTP();
            }

            otps[i] = otp;
        }

        // Display all generated unique OTPs
        System.out.println("10 Unique Six-Digit OTPs:");

        for (int i = 0; i < otps.length; i++) {
            System.out.println("OTP " + (i + 1) + ": " + otps[i]);
        }
    }
}