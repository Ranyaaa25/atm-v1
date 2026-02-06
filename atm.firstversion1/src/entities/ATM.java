package entities;

import java.util.HashMap;
import java.util.Map;

public class ATM {

    private final Map<Integer, Integer> cashInventory = new HashMap<>();
    private int receiptPaper = 4;
    private boolean operational = true;
    private final String firmwareVersion = "1.0.0";

    public ATM() {
        cashInventory.put(100, 8);
        cashInventory.put(50, 7);
        cashInventory.put(20, 20);
        cashInventory.put(10, 24);
    }

    public Map<Integer, Integer> getCashInventory() {
        return cashInventory;
    }

    public double getCashAvailable() {
        return cashInventory.entrySet()
                .stream()
                .mapToDouble(e -> e.getKey() * e.getValue())
                .sum();
    }

    public void dispense(double amount) {
        double remaining = amount;

        for (int note : new int[]{100, 50, 20, 10}) {
            int count = cashInventory.getOrDefault(note, 0);
            int needed = (int) Math.min(count, remaining / note);

            if (needed > 0) {
                cashInventory.put(note, count - needed);
                remaining -= needed * note;
            }
        }

        if (remaining > 0) {
            throw new IllegalStateException("Cannot dispense exact amount.");
        }

        // Receipt paper is handled when printing a receipt, not during dispense.
    }

    public int getReceiptPaper() {
        return receiptPaper;
    }

    public void setReceiptPaper(int receiptPaper) {
        this.receiptPaper = receiptPaper;
    }

    public boolean isOperational() {
        return operational;
    }

    public void setOperational(boolean operational) {
        this.operational = operational;
    }

    public String getFirmwareVersion() {
        return firmwareVersion;
    }
}
