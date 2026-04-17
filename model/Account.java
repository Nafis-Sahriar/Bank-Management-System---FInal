package model;

/*
 * Interface for banking operations
 */
interface BankOperations {
    void deposit(double amount);
    void withdraw(double amount);
}

/*
 * Account class
 */
public class Account implements BankOperations {

    private int accountNumber;
    private int userId;
    private String type;     // SAVINGS / CURRENT
    private double balance;

    /*
     * Constructor
     */
    public Account(int accountNumber, int userId, String type, double balance) {
        this.accountNumber = accountNumber;
        this.userId = userId;
        this.type = type;
        this.balance = balance;
    }

    /*
     * Getters
     */
    public int getAccountNumber() {
        return accountNumber;
    }

    public int getUserId() {
        return userId;
    }

    public String getType() {
        return type;
    }

    public double getBalance() {
        return balance;
    }

    /*
     * Deposit money
     */
    @Override
    public void deposit(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid deposit amount.");
            return;
        }

        balance += amount;

        System.out.println("Deposit successful. New balance: " + balance);
    }

    /*
     * Withdraw money
     */
    @Override
    public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
            return;
        }

        if (amount > balance) {
            System.out.println("Insufficient balance.");
            return;
        }

        balance -= amount;

        System.out.println("Withdrawal successful. New balance: " + balance);
    }

    /*
     * Convert to file format
     */
    @Override
    public String toString() {
        return accountNumber + "," + userId + "," + type + "," + balance;
    }
}