package repositories;

import entities.User;
import java.util.Optional;

public interface UserRepository {
    Optional<User> findByAccountNumber(String accountNumber);
    void save(User user);
}