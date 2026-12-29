
package JavaOOPPrinciples;

import java.util.ArrayList;

/*
 * Q4. Banking System
 * BankAccount is an abstract class.
 * SavingsAccount and CurrentAccount extend BankAccount.
 * Loanable is an interface.
 * Encapsulation protects account information.
 */

abstract class BankAccount {
    private int accountNumber;
    private String holderName;
    private double balance;

    BankAccount(int accountNumber, String holderName,
                double balance) {

        this.accountNumber = accountNumber;
        this.holderName = holderName;

        if (balance >= 0) {
            this.balance = balance;
        }
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful.");
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal successful.");
        } else {
            System.out.println("Invalid withdrawal amount.");
        }
    }

    abstract double calculateInterest();

    void displayDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder Name: " + holderName);
        System.out.println("Balance: " + balance);
        System.out.println("Interest: " + calculateInterest());
    }
}

interface Loanable {
    void applyForLoan();
    boolean calculateLoanEligibility();
}

class SavingsAccount extends BankAccount implements Loanable {

    SavingsAccount(int number, String name, double balance) {
        super(number, name, balance);
    }

    @Override
    double calculateInterest() {
        return getBalance() * 0.05;
    }

    @Override
    public void applyForLoan() {
        System.out.println("Savings account loan application submitted.");
    }

    @Override
    public boolean calculateLoanEligibility() {
        return getBalance() >= 10000;
    }
}

class CurrentAccount extends BankAccount implements Loanable {

    CurrentAccount(int number, String name, double balance) {
        super(number, name, balance);
    }

    @Override
    double calculateInterest() {
        return getBalance() * 0.02;
    }

    @Override
    public void applyForLoan() {
        System.out.println("Current account loan application submitted.");
    }

    @Override
    public boolean calculateLoanEligibility() {
        return getBalance() >= 20000;
    }
}

public class BankingSystem {
    public static void main(String[] args) {

        ArrayList<BankAccount> accounts = new ArrayList<>();

        accounts.add(new SavingsAccount(101, "Aditi", 50000));
        accounts.add(new CurrentAccount(102, "Bhavya", 30000));

        for (BankAccount account : accounts) {

            account.displayDetails();

            Loanable loan = (Loanable) account;

            System.out.println("Loan Eligible: "
                    + loan.calculateLoanEligibility());

            loan.applyForLoan();

            System.out.println("--------------------");
        }
    }
}
