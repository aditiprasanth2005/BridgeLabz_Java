package javaClassAndObject.Level_2;

/*
 * Question 2: Simulate an ATM
 * Create a BankAccount class with accountHolder, accountNumber and balance.
 * Add methods to deposit, withdraw and display the current balance.
 * Hint: Check whether sufficient balance exists before withdrawing money.
 */

class BankAccount {

    String accountHolder;
    long accountNumber;
    double balance;

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Amount Deposited: " + amount);
        } else {
            System.out.println("Invalid Deposit Amount");
        }
    }

    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Amount Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient Balance or Invalid Amount");
        }
    }

    void displayBalance() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Current Balance: " + balance);
    }
}

public class BankAccountATM {

    public static void main(String[] args) {

        // Create a BankAccount object.
        BankAccount account1 = new BankAccount();

        // Assign initial account details.
        account1.accountHolder = "Aditi";
        account1.accountNumber = 123456789;
        account1.balance = 10000.0;

        // Perform deposit and withdrawal operations.
        account1.deposit(5000);
        account1.withdraw(2000);

        // Display the updated account details.
        account1.displayBalance();
    }
}