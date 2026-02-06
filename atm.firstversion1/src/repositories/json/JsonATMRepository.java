package repositories.json;

import entities.ATM;
import repositories.ATMRepository;
import utils.JsonUtils;

public class JsonATMRepository implements ATMRepository {

    @Override
    public ATM load() {
        return JsonUtils.loadATM();
    }

    @Override
    public void save(ATM atm) {
        JsonUtils.saveATM(atm);
    }
}