package controllers;

import entities.User;
import repositories.json.JsonATMRepository;
import repositories.json.JsonTransactionRepository;
import repositories.json.JsonUserRepository;
import services.ATMService;

import java.util.Scanner;

public class UserController {

    private final ATMService atmService = new ATMService(
            new JsonATMRepository(),
            new JsonUserRepository(),
            new JsonTransactionRepository()
    );

    public void run(Scanner scanner, User user) {
        while (true) {
            System.out.println("""
                    ===== USER MENU =====
                    1. Check Balance
                    2. Withdraw
                    3. Deposit
                    4. View Transactions
                    5. Exit
                    """);

            System.out.print("Choose option: ");

            switch (scanner.nextLine()) {
                case "1" -> {
                    double balance = atmService.checkBalance(user);
                    System.out.println("Balance: " + balance);
                }

                case "2" -> {
                    System.out.print("Amount to withdraw: ");
                    double amount = Double.parseDouble(scanner.nextLine());
                    atmService.withdraw(user, amount);
                    System.out.println("Withdrawal successful.");
                    promptReceipt(scanner, "WITHDRAW", amount, user.getBalance(), user.getAccountNumber());
                }

                case "3" -> {
                    System.out.print("Amount to deposit: ");
                    double amount = Double.parseDouble(scanner.nextLine());
                    atmService.deposit(user, amount);
                    System.out.println("Deposit successful.");
                    promptReceipt(scanner, "DEPOSIT", amount, user.getBalance(), user.getAccountNumber());
                }

                case "4" -> {
                    var transactions = atmService.getTransactionsForUser(user);
                    if (transactions.isEmpty()) {
                        System.out.println("No transactions found.");
                    } else {
                        System.out.println("===== TRANSACTIONS =====");
                        for (var t : transactions) {
                            System.out.println(
                                    "Type: " + t.getType() + " | Amount: " + t.getAmount()
                            );
                        }
                    }
                }

                case "5" -> {
                    return;
                }

                default -> System.out.println("Invalid option.");
            }
        }
    }

    private void promptReceipt(
            Scanner scanner,
            String type,
            double amount,
            double balance,
            String accountNumber
    ) {
        System.out.print("Print receipt? (y/n): ");
        String choice = scanner.nextLine().trim().toLowerCase();
        if (!choice.equals("y")) {
            return;
        }

        if (!atmService.tryConsumeReceiptPaper()) {
            System.out.println("No enough papers to print the receipt.");
            return;
        }

        System.out.println("""
                ===== RECEIPT =====
                Account: %s
                Type: %s
                Amount: %.2f
                Balance: %.2f
                ===================
                """.formatted(accountNumber, type, amount, balance));
    }
}
