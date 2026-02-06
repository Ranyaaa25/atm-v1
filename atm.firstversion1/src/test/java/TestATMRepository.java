import entities.ATM;
import repositories.ATMRepository;

public class TestATMRepository implements ATMRepository {
    private ATM atm;

    public TestATMRepository(ATM atm) {
        this.atm = atm;
    }

    @Override
    public ATM load() {
        return atm;
    }

    @Override
    public void save(ATM atm) {
        this.atm = atm;
    }
}
