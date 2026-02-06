import entities.User;
import repositories.UserRepository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class TestUserRepository implements UserRepository {
    private final Map<String, User> users = new HashMap<>();

    public TestUserRepository(User... initialUsers) {
        for (User user : initialUsers) {
            users.put(user.getAccountNumber(), user);
        }
    }

    @Override
    public Optional<User> findByAccountNumber(String accountNumber) {
        return Optional.ofNullable(users.get(accountNumber));
    }

    @Override
    public void save(User user) {
        users.put(user.getAccountNumber(), user);
    }
}
