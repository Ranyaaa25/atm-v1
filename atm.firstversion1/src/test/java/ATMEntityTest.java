import entities.ATM;

public class ATMEntityTest {
    public static void main(String[] args) {
        ATM atm = new ATM();
        double initialCash = atm.getCashAvailable();

        atm.dispense(100);

        double expected = initialCash - 100;
        assert Math.abs(atm.getCashAvailable() - expected) < 0.0001 : "Cash not updated after dispense.";

        System.out.println("ATMEntityTest passed.");
    }
}
