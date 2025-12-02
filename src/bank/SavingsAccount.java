package bank;

public class SavingsAccount extends Account {
    private static final long serialVersionUID = 1L;
    private double interestRate;

    public SavingsAccount(int accountNumber, String name, String email, double initialDeposit) {
        super(accountNumber, name, email, initialDeposit);
        this.interestRate = 3.5; // example interest
    }

    @Override
    public String getAccountType() {
        return "Savings";
    }

    public double getInterestRate() {
        return interestRate;
    }
}
