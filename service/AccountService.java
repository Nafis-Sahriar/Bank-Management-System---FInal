package service;

import model.Account;
import util.FileUtil;

import java.util.ArrayList;
import java.util.List;

public class AccountService {

    private final String ACCOUNT_FILE = "data/accounts.txt";

    /*
     * Create a new account
     */
    public void createAccount(Account account) {

        // Save to file
        FileUtil.writeLine(ACCOUNT_FILE, account.toString());

        System.out.println("Account created successfully!");
    }

    /*
     * Get all accounts of a specific user
     */
    public List<Account> getAccountsByUser(int userId) {

        List<String> lines = FileUtil.readAll(ACCOUNT_FILE);
        List<Account> accounts = new ArrayList<>();

        for (String line : lines) {

            String[] parts = line.split(",");

            int accNumber = Integer.parseInt(parts[0]);
            int uid = Integer.parseInt(parts[1]);
            String type = parts[2];
            double balance = Double.parseDouble(parts[3]);

            if (uid == userId) {
                Account acc = new Account(accNumber, uid, type, balance);
                accounts.add(acc);
            }
        }

        return accounts;
    }

    /*
     * Update an account (overwrite file)
     */
    public void updateAccount(Account updatedAccount) {

        List<String> lines = FileUtil.readAll(ACCOUNT_FILE);
        List<String> newData = new ArrayList<>();

        for (String line : lines) {

            String[] parts = line.split(",");
            int accNumber = Integer.parseInt(parts[0]);

            if (accNumber == updatedAccount.getAccountNumber()) {
                // replace with updated account
                newData.add(updatedAccount.toString());
            } else {
                newData.add(line);
            }
        }

        // overwrite file
        FileUtil.overwrite(ACCOUNT_FILE, newData);
    }
}