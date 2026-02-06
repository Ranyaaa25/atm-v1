package services;

import entities.ATM;
import entities.Transaction;
import entities.TransactionType;
import entities.User;
import repositories.ATMRepository;
import repositories.TransactionRepository;
import repositories.UserRepository;

import java.util.List;
import java.util.stream.Collectors;

public class ATMService {

    private final ATMRepository atmRepository;
    private final UserRepository userRepository;
    private final TransactionRepository transactionRepository;

    public ATMService(
            ATMRepository atmRepository,
            UserRepository userRepository,
            TransactionRepository transactionRepository
    ) {
        this.atmRepository = atmRepository;
        this.userRepository = userRepository;
        this.transactionRepository = transactionRepository;
    }

    /* ================= BALANCE ================= */

    public double checkBalance(User user) {
        return user.getBalance();
    }

    /* ================= WITHDRAW ================= */

    public void withdraw(User user, double amount) {
        ATM atm = atmRepository.load();

        if (!atm.isOperational()) {
            throw new IllegalStateException("ATM is out of service.");
        }

        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid amount.");
        }

        if (user.getBalance() < amount) {
            throw new IllegalStateException("Insufficient account balance.");
        }

        if (atm.getCashAvailable() < amount) {
            throw new IllegalStateException("ATM does not have enough cash.");
        }

        user.withdraw(amount);
        atm.dispense(amount);

        userRepository.save(user);
        atmRepository.save(atm);

        transactionRepository.save(
                new Transaction(
                        user.getAccountNumber(),
                        TransactionType.WITHDRAW,
                        amount
                )
        );
    }

    /* ================= DEPOSIT ================= */

    public void deposit(User user, double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Invalid deposit amount.");
        }

        user.deposit(amount);
        userRepository.save(user);

        transactionRepository.save(
                new Transaction(
                        user.getAccountNumber(),
                        TransactionType.DEPOSIT,
                        amount
                )
        );
    }

    /* ================= TRANSACTIONS ================= */

    public List<Transaction> getTransactionsForUser(User user) {
        return transactionRepository.findAll()
                .stream()
                .filter(t -> t.getAccountNumber().equals(user.getAccountNumber()))
                .collect(Collectors.toList());
    }

    public boolean tryConsumeReceiptPaper() {
        ATM atm = atmRepository.load();
        int paper = atm.getReceiptPaper();
        if (paper <= 0) {
            return false;
        }

        atm.setReceiptPaper(paper - 1);
        atmRepository.save(atm);
        return true;
    }
}
