package bankingAppProject.model;

public class SavingsAccount extends BankAccount {
    private static final double INTEREST_RATE = 0.03;

    public SavingsAccount(String accountNumber, AccountOwner owner, Bank bank, double balance) {
        super(accountNumber, owner, bank, balance);
    }

    public double getCompoundInterestAmount() {
        return getBalance() * INTEREST_RATE;
    }
}