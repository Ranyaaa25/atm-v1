import entities.ATM;
import entities.Transaction;
import entities.TransactionType;
import entities.User;
import services.ATMService;

import java.util.List;

public class ATMServiceTest {
    public static void main(String[] args) {
        ATM atm = new ATM();
        User user = new User("555", "0000", 200);

        TestATMRepository atmRepository = new TestATMRepository(atm);
        TestUserRepository userRepository = new TestUserRepository(user);
        TestTransactionRepository transactionRepository = new TestTransactionRepository();

        ATMService service = new ATMService(atmRepository, userRepository, transactionRepository);

        service.deposit(user, 50);
        assert Math.abs(user.getBalance() - 250) < 0.0001 : "Deposit did not update balance.";

        service.withdraw(user, 100);
        assert Math.abs(user.getBalance() - 150) < 0.0001 : "Withdraw did not update balance.";

        List<Transaction> transactions = transactionRepository.findAll();
        assert transactions.size() == 2 : "Expected 2 transactions.";
        assert transactions.get(0).getType() == TransactionType.DEPOSIT : "First transaction should be deposit.";
        assert transactions.get(1).getType() == TransactionType.WITHDRAW : "Second transaction should be withdraw.";

        System.out.println("ATMServiceTest passed.");
    }
}
