
package JavaInheritance;

/*
 * Q8. Bank Account Types
 * BankAccount is the superclass.
 * SavingsAccount, CheckingAccount and FixedDepositAccount
 * are subclasses demonstrating hierarchical inheritance.
 */

class BankAccount {
    int accountNumber;
    double balance;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void displayAccountType() {
        System.out.println("General Bank Account");
    }
}

class SavingsAccount extends BankAccount {
    double interestRate;

    SavingsAccount(int accountNumber, double balance,
                   double interestRate) {
        super(accountNumber, balance);
        this.interestRate = interestRate;
    }

    @Override
    void displayAccountType() {
        System.out.println("\nSavings Account");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println("Interest Rate: " + interestRate + "%");
    }
}

class CheckingAccount extends BankAccount {
    double withdrawalLimit;

    CheckingAccount(int accountNumber, double balance,
                    double withdrawalLimit) {
        super(accountNumber, balance);
        this.withdrawalLimit = withdrawalLimit;
    }

    @Override
    void displayAccountType() {
        System.out.println("\nChecking Account");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println("Withdrawal Limit: " + withdrawalLimit);
    }
}

class FixedDepositAccount extends BankAccount {
    int depositDuration;

    FixedDepositAccount(int accountNumber, double balance,
                        int depositDuration) {
        super(accountNumber, balance);
        this.depositDuration = depositDuration;
    }

    @Override
    void displayAccountType() {
        System.out.println("\nFixed Deposit Account");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println("Duration: " + depositDuration + " years");
    }
}

public class BankAccountTypes {
    public static void main(String[] args) {

        BankAccount[] accounts = {
                new SavingsAccount(101, 50000, 5.5),
                new CheckingAccount(102, 30000, 10000),
                new FixedDepositAccount(103, 100000, 3)
        };

        // Runtime polymorphism
        for (BankAccount account : accounts) {
            account.displayAccountType();
        }
    }
}
