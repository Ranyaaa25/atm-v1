import entities.Transaction;
import repositories.TransactionRepository;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TestTransactionRepository implements TransactionRepository {
    private final List<Transaction> transactions = new ArrayList<>();

    @Override
    public void save(Transaction transaction) {
        transactions.add(transaction);
    }

    @Override
    public List<Transaction> findAll() {
        return Collections.unmodifiableList(transactions);
    }
}
