package utils;

import entities.ATM;
import entities.Transaction;
import entities.TransactionType;
import entities.User;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.io.FileWriter;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class JsonUtils {

    private static final String USERS_FILE = "data/users.json";
    private static final String ATM_FILE = "data/atm.json";
    private static final String TRANSACTIONS_FILE = "data/transactions.json";

    /* ================= USERS ================= */

    public static List<User> loadUsers() {
        List<User> users = new ArrayList<>();

        try {
            File file = new File(USERS_FILE);
            if (!file.exists()) return users;

            JSONArray array = new JSONArray(Files.readString(file.toPath()));

            for (int i = 0; i < array.length(); i++) {
                JSONObject obj = array.getJSONObject(i);

                User user = new User(
                        obj.getString("accountNumber"),
                        obj.getString("pin"),
                        obj.getDouble("balance")
                );

                users.add(user);
            }
        } catch (Exception ignored) {}

        return users;
    }

    public static void saveUsers(List<User> users) {
        JSONArray array = new JSONArray();

        for (User u : users) {
            JSONObject obj = new JSONObject();
            obj.put("accountNumber", u.getAccountNumber());
            obj.put("pin", u.getPin());
            obj.put("balance", u.getBalance());
            array.put(obj);
        }

        writeToFile(USERS_FILE, array.toString(2));
    }

    /* ================= ATM ================= */

    public static ATM loadATM() {
        try {
            File file = new File(ATM_FILE);
            if (!file.exists()) return new ATM();

            JSONObject obj = new JSONObject(Files.readString(file.toPath()));
            ATM atm = new ATM();

            JSONObject cashJson = obj.getJSONObject("cashInventory");
            Map<Integer, Integer> cash = atm.getCashInventory();
            cash.clear();

            for (String key : cashJson.keySet()) {
                cash.put(Integer.parseInt(key), cashJson.getInt(key));
            }

            if (obj.has("receiptPaper")) {
                atm.setReceiptPaper(obj.getInt("receiptPaper"));
            }

            if (obj.has("operational")) {
                atm.setOperational(obj.getBoolean("operational"));
            }

            return atm;
        } catch (Exception e) {
            return new ATM();
        }
    }

    public static void saveATM(ATM atm) {
        JSONObject obj = new JSONObject();

        JSONObject cash = new JSONObject();
        for (Map.Entry<Integer, Integer> e : atm.getCashInventory().entrySet()) {
            cash.put(String.valueOf(e.getKey()), e.getValue());
        }

        obj.put("cashInventory", cash);
        obj.put("receiptPaper", atm.getReceiptPaper());
        obj.put("operational", atm.isOperational());
        obj.put("firmwareVersion", atm.getFirmwareVersion());

        writeToFile(ATM_FILE, obj.toString(2));
    }

    /* ================= TRANSACTIONS ================= */

    public static List<Transaction> loadTransactions() {
        List<Transaction> list = new ArrayList<>();

        try {
            File file = new File(TRANSACTIONS_FILE);
            if (!file.exists()) return list;

            JSONArray array = new JSONArray(Files.readString(file.toPath()));

            for (int i = 0; i < array.length(); i++) {
                JSONObject obj = array.getJSONObject(i);

                list.add(new Transaction(
                        obj.getString("accountNumber"),
                        TransactionType.valueOf(obj.getString("type")),
                        obj.getDouble("amount")
                ));
            }
        } catch (Exception ignored) {}

        return list;
    }

    public static void saveTransactions(List<Transaction> transactions) {
        JSONArray array = new JSONArray();

        for (Transaction t : transactions) {
            JSONObject obj = new JSONObject();
            obj.put("accountNumber", t.getAccountNumber());
            obj.put("type", t.getType().name());
            obj.put("amount", t.getAmount());
            obj.put("timestamp", t.getTimestamp().toString());
            array.put(obj);
        }

        writeToFile(TRANSACTIONS_FILE, array.toString(2));
    }

    /* ================= HELPER ================= */

    private static void writeToFile(String path, String content) {
        try (FileWriter writer = new FileWriter(path)) {
            writer.write(content);
        } catch (Exception e) {
            throw new RuntimeException("Failed to write " + path, e);
        }
    }
}
