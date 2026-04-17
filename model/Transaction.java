package model;

/*
 * Transaction model class
 */
public class Transaction {

    private int transactionId;
    private int fromAccount;
    private int toAccount;
    private double amount;
    private String type;

    /*
     * Constructor
     */
    public Transaction(int transactionId, int fromAccount, int toAccount, double amount, String type) {
        this.transactionId = transactionId;
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
        this.amount = amount;
        this.type = type;
    }

    /*
     * Getters
     */
    public int getTransactionId() {
        return transactionId;
    }

    public int getFromAccount() {
        return fromAccount;
    }

    public int getToAccount() {
        return toAccount;
    }

    public double getAmount() {
        return amount;
    }

    public String getType() {
        return type;
    }

    /*
     * Convert to file format
     */
    @Override
    public String toString() {
        return transactionId + "," + fromAccount + "," + toAccount + "," + amount + "," + type;
    }
}