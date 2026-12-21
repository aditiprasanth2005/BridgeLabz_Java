package javaMethods.Level_3;

/*
 * Question 7 - Unique OTP Generator
 * Input: None
 * Output: Ten unique six-digit OTP numbers
 * Hint => Use Math.random() and an array.
 * Author: Aditi Prasanth
 * Date: 21/12/2026
 */

public class UniqueOTPGenerator {

    static int generateOTP() {

        return (int) (Math.random() * 900000) + 100000;
    }

    static boolean areUnique(int[] otp) {

        for (int i = 0; i < otp.length; i++) {

            for (int j = i + 1; j < otp.length; j++) {

                if (otp[i] == otp[j]) {
                    return false;
                }
            }
        }

        return true;
    }

    public static void main(String[] args) {

        int[] otp = new int[10];

        // Generate OTPs
        for (int i = 0; i < otp.length; i++) {
            otp[i] = generateOTP();
        }

        // Check uniqueness
        while (!areUnique(otp)) {

            for (int i = 0; i < otp.length; i++) {
                otp[i] = generateOTP();
            }
        }

        System.out.println("Unique OTP Numbers:");

        for (int i = 0; i < otp.length; i++) {
            System.out.println(otp[i]);
        }
    }
}