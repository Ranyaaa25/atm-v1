package controllers;

import entities.User;
import services.AuthenticationService;

import java.util.Scanner;

public class ATMController {

    private final AuthenticationService authService = new AuthenticationService();

    public void start() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("""
                    ===== ATM SYSTEM =====
                    1. User Login
                    2. Technician Login
                    3. Exit
                    """);

            System.out.print("Choose option: ");
            String choice = scanner.nextLine();

            switch (choice) {

                case "1" -> {
                    User user = authService.authenticateUser(scanner);

                    if (user != null) {
                        new UserController().run(scanner, user);
                    }
                }

                case "2" -> {
                    if (authService.authenticateTechnician(scanner)) {
                        new TechnicianController().run(scanner);
                    }
                }

                case "3" -> {
                    System.out.println("Exiting system...");
                    System.exit(0);
                }

                default -> System.out.println("Invalid option.");
            }
        }
    }
}