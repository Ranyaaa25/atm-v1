package services;

import entities.User;
import repositories.json.JsonUserRepository;

import java.util.Scanner;

public class AuthenticationService {

    private final JsonUserRepository userRepository = new JsonUserRepository();

    public User authenticateUser(Scanner scanner) {
        System.out.print("Enter account number: ");
        String account = scanner.nextLine();

        System.out.print("Enter PIN: ");
        String pin = scanner.nextLine();

        return userRepository.findByAccountNumber(account)
                .filter(u -> u.getPin().equals(pin))
                .orElseGet(() -> {
                    System.out.println("Invalid credentials.");
                    return null;
                });
    }

    public boolean authenticateTechnician(Scanner scanner) {
        System.out.print("Technician username: ");
        String username = scanner.nextLine();

        System.out.print("Technician PIN: ");
        String pin = scanner.nextLine();

        if ("ranya".equals(username) && "1234".equals(pin)) {
            System.out.println("Technician logged in");
            return true;
        }

        System.out.println("Invalid technician credentials.");
        return false;
    }
}
