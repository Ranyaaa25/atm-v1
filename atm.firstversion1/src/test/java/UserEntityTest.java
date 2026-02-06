import entities.User;

public class UserEntityTest {
    public static void main(String[] args) {
        User user = new User("123", "4321", 100);

        user.deposit(50);
        assert Math.abs(user.getBalance() - 150) < 0.0001 : "Deposit failed.";

        user.withdraw(30);
        assert Math.abs(user.getBalance() - 120) < 0.0001 : "Withdraw failed.";

        assert user.authenticate("4321") : "PIN authentication failed.";

        System.out.println("UserEntityTest passed.");
    }
}
