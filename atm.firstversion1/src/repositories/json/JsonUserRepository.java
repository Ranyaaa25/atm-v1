package repositories.json;

import entities.User;
import repositories.UserRepository;
import utils.JsonUtils;

import java.util.List;
import java.util.Optional;

public class JsonUserRepository implements UserRepository {

    @Override
    public Optional<User> findByAccountNumber(String accountNumber) {
        List<User> users = JsonUtils.loadUsers();

        return users.stream()
                .filter(user -> user.getAccountNumber().equals(accountNumber))
                .findFirst();
    }

    @Override
    public void save(User user) {
        List<User> users = JsonUtils.loadUsers();

        // Remove old version of the user if exists
        users.removeIf(u ->
                u.getAccountNumber().equals(user.getAccountNumber())
        );

        users.add(user);

        JsonUtils.saveUsers(users);
    }
}