package JavaClassFundamentals.accessModifiers;

/*
 * Q3. Bank Account Management
 * Create a BankAccount class with public accountNumber,
 * protected accountHolder and private balance.
 * Use public methods to access and modify balance.
 * Create a SavingsAccount subclass to demonstrate inheritance.
 */

class BankAccount {
    public long accountNumber;       // Accessible from anywhere
    protected String accountHolder; // Accessible within package and subclasses
    private double balance;          // Direct access restricted to BankAccount

    // Constructor to initialise bank account details
    BankAccount(long number, String holder, double b) {
        accountNumber = number;
        accountHolder = holder;
        balance = b;
    }

    // Getter to retrieve the private balance
    public double getBalance() {
        return balance;
    }

    // Setter to update balance only if the new value is non-negative
    public void setBalance(double b) {
        if (b >= 0) {
            balance = b;
        }
    }
}

// SavingsAccount inherits BankAccount
class SavingsAccount extends BankAccount {

    // super() initialises the inherited account details
    SavingsAccount(long number, String holder, double b) {
        super(number, holder, b);
    }

    void displayDetails() {
        System.out.println("Account Number: " + accountNumber); // Public access
        System.out.println("Account Holder: " + accountHolder); // Protected access
        System.out.println("Balance: " + getBalance());         // Private balance via getter
    }
}

public class BankAccountManagement {
    public static void main(String[] args) {

        // Creating a SavingsAccount object
        SavingsAccount a1 = new SavingsAccount(123456789, "Aditi", 25000);

        a1.displayDetails(); // Displaying account details

        a1.setBalance(30000); // Updating balance through setter

        System.out.println("Updated Balance: " + a1.getBalance()); // Retrieving updated balance
    }
}