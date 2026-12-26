package javaClassAndObject.Level_2;

/*
 * Question 3: Check Palindrome String
 * Create a PalindromeChecker class with a text attribute.
 * Add methods to check whether the text is a palindrome and display the result.
 * Hint: Compare characters from the beginning and end of the string.
 */

class PalindromeChecker {

    String text;

    boolean isPalindrome() {
        int start = 0;
        int end = text.length() - 1;

        while (start < end) {
            if (text.charAt(start) != text.charAt(end)) {
                return false;
            }

            start++;
            end--;
        }

        return true;
    }

    void displayResult() {
        if (isPalindrome()) {
            System.out.println(text + " is a Palindrome");
        } else {
            System.out.println(text + " is not a Palindrome");
        }
    }
}

public class PalindromeCheckerProgram {

    public static void main(String[] args) {

        // Create a PalindromeChecker object.
        PalindromeChecker checker1 = new PalindromeChecker();

        // Assign text to check.
        checker1.text = "madam";

        // Display the palindrome result.
        checker1.displayResult();
    }
}