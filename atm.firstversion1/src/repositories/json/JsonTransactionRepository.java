package repositories.json;

import entities.Transaction;
import repositories.TransactionRepository;
import utils.JsonUtils;

import java.util.List;

public class JsonTransactionRepository implements TransactionRepository {

    @Override
    public void save(Transaction transaction) {
        List<Transaction> transactions = JsonUtils.loadTransactions();
        transactions.add(transaction);
        JsonUtils.saveTransactions(transactions);
    }

    @Override
    public List<Transaction> findAll() {
        return JsonUtils.loadTransactions();
    }
}