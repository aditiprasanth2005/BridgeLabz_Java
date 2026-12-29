package JavaObjectModelling;

/*
 * Q2. Bank and Account Holders - Association
 * A Bank is associated with multiple Customers.
 * A Customer can have multiple accounts.
 */

import java.util.ArrayList;

class BankAccount {
    int accountNumber;
    double balance;
    Bank bank;

    BankAccount(int accountNumber, double balance, Bank bank) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.bank = bank;
    }
}

class Customer {
    String name;
    ArrayList<BankAccount> accounts = new ArrayList<>();

    Customer(String name) {
        this.name = name;
    }

    // Customer can view the balance of all their accounts
    void viewBalance() {
        System.out.println("\nCustomer: " + name);

        for (BankAccount account : accounts) {
            System.out.println("Account: " + account.accountNumber);
            System.out.println("Bank: " + account.bank.bankName);
            System.out.println("Balance: " + account.balance);
        }
    }
}

class Bank {
    String bankName;
    ArrayList<Customer> customers = new ArrayList<>();

    Bank(String bankName) {
        this.bankName = bankName;
    }

    // Bank opens an account for a customer
    void openAccount(Customer customer, int accountNumber, double balance) {

        BankAccount account =
                new BankAccount(accountNumber, balance, this);

        customer.accounts.add(account);

        if (!customers.contains(customer)) {
            customers.add(customer);
        }

        System.out.println("Account opened successfully!");
    }
}

public class BankAssociation {
    public static void main(String[] args) {

        Bank bank = new Bank("HDFC");

        Customer c1 = new Customer("Aditi");
        Customer c2 = new Customer("Bhavya");

        // Opening multiple accounts for customers
        bank.openAccount(c1, 101, 50000);
        bank.openAccount(c1, 102, 25000);
        bank.openAccount(c2, 103, 75000);

        // Customers access their account balances
        c1.viewBalance();
        c2.viewBalance();
    }
}
