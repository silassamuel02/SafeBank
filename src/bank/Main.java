package bank;

import java.util.ArrayList;
import java.util.Map;
import java.util.Scanner;

public class Main {
    private static Bank bank = new Bank();
    private static AutoSaveThread autoSaver;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        autoSaver = new AutoSaveThread(bank, 30000); // autosave every 30s
        autoSaver.start();

        System.out.println("==== Welcome to SafeBank ====");
        boolean running = true;

        while (running) {
            showMenu();
            System.out.print("Enter choice: ");
            String choice = sc.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> createAccountFlow(sc);
                    case "2" -> depositFlow(sc);
                    case "3" -> withdrawFlow(sc);
                    case "4" -> balanceFlow(sc);
                    case "5" -> transactionsFlow(sc);
                    case "6" -> listAccountsFlow();
                    case "7" -> {
                        exitFlow();
                        running = false;
                    }
                    default -> System.out.println("Invalid choice. Try again.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
            System.out.println();
        }

        sc.close();
        System.out.println("SafeBank exited. Goodbye!");
    }

    private static void showMenu() {
        System.out.println("""
                1. Create Account
                2. Deposit
                3. Withdraw
                4. Check Balance
                5. View Transactions
                6. List All Accounts (admin)
                7. Exit""");
    }

    private static void createAccountFlow(Scanner sc) throws InvalidAmountException {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Email: ");
        String email = sc.nextLine();
        System.out.print("Account Type (S for Savings / C for Current): ");
        String type = sc.nextLine();
        System.out.print("Initial Deposit: ");
        double init = Double.parseDouble(sc.nextLine());
        int accNo = bank.createAccount(name, email, type, init);
        System.out.println("Account created successfully! Account Number: " + accNo);
    }

    private static void depositFlow(Scanner sc) throws InvalidAmountException {
        System.out.print("Enter Account Number: ");
        int accNo = Integer.parseInt(sc.nextLine());
        System.out.print("Enter Amount to Deposit: ");
        double amt = Double.parseDouble(sc.nextLine());
        bank.deposit(accNo, amt);
        System.out.printf("Deposit successful. New balance: %.2f%n", bank.checkBalance(accNo));
    }

    private static void withdrawFlow(Scanner sc)
            throws InvalidAmountException, InsufficientFundsException {
        System.out.print("Enter Account Number: ");
        int accNo = Integer.parseInt(sc.nextLine());
        System.out.print("Enter Amount to Withdraw: ");
        double amt = Double.parseDouble(sc.nextLine());
        bank.withdraw(accNo, amt);
        System.out.printf("Withdrawal successful. New balance: %.2f%n", bank.checkBalance(accNo));
    }

    private static void balanceFlow(Scanner sc) {
        System.out.print("Enter Account Number: ");
        int accNo = Integer.parseInt(sc.nextLine());
        System.out.printf("Balance: %.2f%n", bank.checkBalance(accNo));
    }

    private static void transactionsFlow(Scanner sc) {
        System.out.print("Enter Account Number: ");
        int accNo = Integer.parseInt(sc.nextLine());
        ArrayList<Transaction> txns = bank.getTransactions(accNo);
        if (txns.isEmpty())
            System.out.println("No transactions found.");
        else {
            System.out.println("Transactions:");
            for (Transaction t : txns)
                System.out.println(" - " + t);
        }
    }

    private static void listAccountsFlow() {
        System.out.println("=== All Accounts ===");
        for (Map.Entry<Integer, Account> e : bank.listAllAccounts().entrySet()) {
            System.out.println(e.getValue());
        }
    }

    private static void exitFlow() {
        System.out.println("Saving data before exit...");
        autoSaver.terminate();
        bank.autoSave();
    }
}
