package bank;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;

public class FileHandler {
    private static final String ACCOUNTS_FILE = "accounts.dat";
    private static final String TRANSACTIONS_FILE = "transactions.dat";

    public static void saveAccounts(HashMap<Integer, Account> accounts) throws IOException {
        synchronized (FileHandler.class) {
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ACCOUNTS_FILE))) {
                oos.writeObject(accounts);
            }
        }
    }

    @SuppressWarnings("unchecked")
    public static HashMap<Integer, Account> loadAccounts() {
        synchronized (FileHandler.class) {
            File f = new File(ACCOUNTS_FILE);
            if (!f.exists()) return new HashMap<>();
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
                return (HashMap<Integer, Account>) ois.readObject();
            } catch (Exception e) {
                System.out.println("Failed to load accounts: " + e.getMessage());
                return new HashMap<>();
            }
        }
    }

    public static void saveTransactions(HashMap<Integer, ArrayList<Transaction>> txns) throws IOException {
        synchronized (FileHandler.class) {
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(TRANSACTIONS_FILE))) {
                oos.writeObject(txns);
            }
        }
    }

    @SuppressWarnings("unchecked")
    public static HashMap<Integer, ArrayList<Transaction>> loadTransactions() {
        synchronized (FileHandler.class) {
            File f = new File(TRANSACTIONS_FILE);
            if (!f.exists()) return new HashMap<>();
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
                return (HashMap<Integer, ArrayList<Transaction>>) ois.readObject();
            } catch (Exception e) {
                System.out.println("Failed to load transactions: " + e.getMessage());
                return new HashMap<>();
            }
        }
    }
}
