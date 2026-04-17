package service;

import model.Account;
import model.Transaction;
import util.FileUtil;

import java.util.ArrayList;
import java.util.List;

public class TransactionService {

    private final String TRANSACTION_FILE = "data/transactions.txt";

    private AccountService accountService = new AccountService();

    /*
     * Transfer money between accounts
     */
    public void transferMoney(int fromAccNum, int toAccNum, double amount) {

        if (fromAccNum == toAccNum) {
            System.out.println("Cannot transfer to the same account.");
            return;
        }

        if (amount <= 0) {
            System.out.println("Invalid transfer amount.");
            return;
        }

        List<Account> allAccounts = getAllAccounts();

        Account fromAccount = null;
        Account toAccount = null;

        // Find accounts
        for (Account acc : allAccounts) {
            if (acc.getAccountNumber() == fromAccNum) {
                fromAccount = acc;
            }
            if (acc.getAccountNumber() == toAccNum) {
                toAccount = acc;
            }
        }

        // Validation
        if (fromAccount == null || toAccount == null) {
            System.out.println("Invalid account number.");
            return;
        }

        // Withdraw from sender
        double oldBalance = fromAccount.getBalance();

        fromAccount.withdraw(amount);

        // If balance didn't change → withdraw failed
        if (fromAccount.getBalance() == oldBalance) {
            System.out.println("Transfer failed.");
            return;
        }

        // Deposit to receiver
        toAccount.deposit(amount);

        // Update both accounts in file
        accountService.updateAccount(fromAccount);
        accountService.updateAccount(toAccount);

        // Save transaction
        Transaction t = new Transaction(generateTransactionId(), fromAccNum, toAccNum, amount, "TRANSFER");
        saveTransaction(t);

        System.out.println("Transfer successful!");
    }

    /*
     * Save transaction to file
     */
    public void saveTransaction(Transaction transaction) {
        FileUtil.writeLine(TRANSACTION_FILE, transaction.toString());
    }

    /*
     * Get all transactions
     */
    public List<String> getAllTransactions() {
        return FileUtil.readAll(TRANSACTION_FILE);
    }

    /*
     * Generate simple transaction ID
     */
    private int generateTransactionId() {
        List<String> transactions = FileUtil.readAll(TRANSACTION_FILE);
        return transactions.size() + 1;
    }

    /*
     * Helper: get all accounts
     */
    private List<Account> getAllAccounts() {

        List<String> lines = FileUtil.readAll("data/accounts.txt");
        List<Account> accounts = new ArrayList<>();

        for (String line : lines) {
            String[] parts = line.split(",");

            int accNumber = Integer.parseInt(parts[0]);
            int userId = Integer.parseInt(parts[1]);
            String type = parts[2];
            double balance = Double.parseDouble(parts[3]);

            accounts.add(new Account(accNumber, userId, type, balance));
        }

        return accounts;
    }

    public List<String> getTransactionsByAccount(int accountNumber) {

        List<String> all = FileUtil.readAll(TRANSACTION_FILE);
        List<String> result = new ArrayList<>();

        for (String line : all) {

            String[] parts = line.split(",");

            int fromAcc = Integer.parseInt(parts[1]);
            int toAcc = Integer.parseInt(parts[2]);

            // If this account is involved
            if (fromAcc == accountNumber || toAcc == accountNumber) {
                result.add(line);
            }
        }

        return result;
    }

    public void printTransactions(List<String> transactions) {

        if (transactions.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }

        for (String line : transactions) {

            String[] p = line.split(",");

            int id = Integer.parseInt(p[0]);
            int from = Integer.parseInt(p[1]);
            int to = Integer.parseInt(p[2]);
            double amount = Double.parseDouble(p[3]);
            String type = p[4];

            System.out.println("ID: " + id +
                    " | Type: " + type +
                    " | From: " + from +
                    " | To: " + to +
                    " | Amount: " + amount);
        }
    }
}