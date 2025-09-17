package bankingAppProject.model;

public class ExpenseAccount extends BankAccount {
    private static final double INTEREST_LOAN = 0.02;

    public ExpenseAccount(String accountNumber, AccountOwner owner, Bank bank, double balance) {
        super(accountNumber, owner, bank, balance);
    }

    public double getInterestLoan() {
        return getBalance() * INTEREST_LOAN;
    }
}