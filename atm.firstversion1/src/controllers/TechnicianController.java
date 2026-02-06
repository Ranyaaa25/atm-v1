package controllers;

import entities.ATM;
import repositories.json.JsonATMRepository;
import repositories.json.JsonTransactionRepository;

import java.util.Scanner;

public class TechnicianController {

    private final JsonATMRepository atmRepository = new JsonATMRepository();
    private final JsonTransactionRepository transactionRepository = new JsonTransactionRepository();

    public void run(Scanner scanner) {
        while (true) {
            System.out.println("\n===== TECHNICIAN MENU =====");
            System.out.println("1. View ATM status");
            System.out.println("2. Exit to ATM menu");
            System.out.print("Choose option: ");

            switch (scanner.nextLine()) {
                case "1" -> showATMStatus();
                case "2" -> { return; }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private void showATMStatus() {
        ATM atm = atmRepository.load();

        System.out.println("Cash inventory:");
        atm.getCashInventory().entrySet()
                .stream()
                .sorted((a, b) -> Integer.compare(b.getKey(), a.getKey()))
                .forEach(e -> System.out.println("  " + e.getKey() + " x " + e.getValue()));
        System.out.println("Receipt paper left: " + atm.getReceiptPaper());
    }
}
