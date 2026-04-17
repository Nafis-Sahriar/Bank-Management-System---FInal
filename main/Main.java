package main;

import model.Account;
import model.User;
import service.AuthService;
import service.AccountService;
import service.TransactionService;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        AuthService auth = new AuthService();
        AccountService accountService = new AccountService();
        TransactionService transactionService = new TransactionService();

        User currentUser = null;

        while (true) {

            System.out.println("\n=== Welcome to Banking System ===");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            int choice = sc.nextInt();

            if (choice == 1) {
                // REGISTER
                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Email: ");
                String email = sc.nextLine();

                System.out.print("Enter Password: ");
                String password = sc.nextLine();

                User user = new User(id, name, email, password, "CUSTOMER");
                auth.register(user);

            } else if (choice == 2) {
                // LOGIN
                sc.nextLine();
                System.out.print("Enter Email: ");
                String email = sc.nextLine();

                System.out.print("Enter Password: ");
                String password = sc.nextLine();

                currentUser = auth.login(email, password);

                if (currentUser != null) {
                    // USER MENU
                    while (true) {

                        System.out.println("\n=== User Menu ===");
                        System.out.println("1. Create Account");
                        System.out.println("2. View My Accounts");
                        System.out.println("3. Deposit");
                        System.out.println("4. Withdraw");
                        System.out.println("5. Transfer");
                        System.out.println("6. View Transactions");
                        System.out.println("7. Logout");

                        int userChoice = sc.nextInt();

                        if (userChoice == 1) {
                            // CREATE ACCOUNT
                            System.out.print("Enter Account Number: ");
                            int accNum = sc.nextInt();
                            sc.nextLine();

                            System.out.print("Enter Type (SAVINGS/CURRENT): ");
                            String type = sc.nextLine();

                            Account acc = new Account(accNum, currentUser.getId(), type, 0);
                            accountService.createAccount(acc);

                        } else if (userChoice == 2) {
                            // VIEW ACCOUNTS
                            List<Account> accounts = accountService.getAccountsByUser(currentUser.getId());

                            for (Account acc : accounts) {
                                System.out.println(acc);
                            }

                        } else if (userChoice == 3) {
                            // DEPOSIT
                            System.out.print("Enter Account Number: ");
                            int accNum = sc.nextInt();

                            System.out.print("Enter Amount: ");
                            double amount = sc.nextDouble();

                            List<Account> accounts = accountService.getAccountsByUser(currentUser.getId());

                            for (Account acc : accounts) {
                                if (acc.getAccountNumber() == accNum) {
                                    acc.deposit(amount);
                                    accountService.updateAccount(acc);
                                }
                            }

                        } else if (userChoice == 4) {
                            // WITHDRAW
                            System.out.print("Enter Account Number: ");
                            int accNum = sc.nextInt();

                            System.out.print("Enter Amount: ");
                            double amount = sc.nextDouble();

                            List<Account> accounts = accountService.getAccountsByUser(currentUser.getId());

                            for (Account acc : accounts) {
                                if (acc.getAccountNumber() == accNum) {
                                    acc.withdraw(amount);
                                    accountService.updateAccount(acc);
                                }
                            }

                        } else if (userChoice == 5) {
                            // TRANSFER
                            System.out.print("From Account: ");
                            int from = sc.nextInt();

                            System.out.print("To Account: ");
                            int to = sc.nextInt();

                            System.out.print("Amount: ");
                            double amount = sc.nextDouble();

                            transactionService.transferMoney(from, to, amount);

                        } else if (userChoice == 6) {
                            // TRANSACTION HISTORY
                            System.out.print("Enter Account Number: ");
                            int accNum = sc.nextInt();

                            List<String> history = transactionService.getTransactionsByAccount(accNum);
                            transactionService.printTransactions(history);

                        } else if (userChoice == 7) {
                            // LOGOUT
                            System.out.println("Logged out.");
                            break;
                        }
                    }
                }

            } else if (choice == 3) {
                System.out.println("Exiting system...");
                break;
            }
        }

        sc.close();
    }
}