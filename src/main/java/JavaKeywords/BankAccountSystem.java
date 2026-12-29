package JavaKeywords;

/*
 * Q1. Bank Account System
 * Demonstrate this, static, final and instanceof.
 * Use a static bank name and account counter.
 * Use final for account number and this for constructor initialisation.
 * Check the object's type using instanceof.
 */

class BankAccount {

    static String bankName = "HDFC"; // Shared bank name for all accounts

    final double accountNumber; // Cannot be reassigned after initialisation

    String accountHolderName; // Each account has its own holder name

    static int noOfAcc = 0; // Shared counter to track total accounts

    // Constructor initialises account details using this
    BankAccount(String accountHolderName, double accountNumber) {
        this.accountHolderName = accountHolderName; // Assign parameter to instance variable
        this.accountNumber = accountNumber; // Initialise final account number
        noOfAcc++; // Increase shared account counter whenever an object is created
    }

    // Static method displays the total number of accounts
    static void getTotalAccounts() {
        System.out.println("Total no of accounts: " + noOfAcc);
    }

    // Instance method displays individual account details
    void displayDetails() {
        System.out.println("Bank Name: " + bankName);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Account Number: " + accountNumber);
    }
}

public class BankAccountSystem {

    public static void main(String[] args) {

        // Creating two BankAccount objects
        BankAccount b1 = new BankAccount("Aditi", 101);
        BankAccount b2 = new BankAccount("Bhavya", 102);

        // Checking whether b1 belongs to BankAccount class
        if (b1 instanceof BankAccount) {
            System.out.println("b1 is a BankAccount object");
            b1.displayDetails();
        }

        System.out.println();

        // Checking whether b2 belongs to BankAccount class
        if (b2 instanceof BankAccount) {
            System.out.println("b2 is a BankAccount object");
            b2.displayDetails();
        }

        System.out.println();

        // Calling static method using the class name
        BankAccount.getTotalAccounts();
    }
}