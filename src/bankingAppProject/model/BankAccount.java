package bankingAppProject.model;

import bankingAppProject.controller.AbstractAccount;
import bankingAppProject.controller.BankAccountInterface;
import bankingAppProject.enums.AccountType;
import bankingAppProject.exceptions.MaximalWithdrawException;


public class BankAccount extends AbstractAccount implements BankAccountInterface {
    public static final double MAXIMAL_WITHDRAW = 1000.0;

    public BankAccount(String accountNumber, AccountOwner owner, Bank bank, double balance) {
        super(accountNumber, owner, bank, balance);
    }

    @Override
    public void deposit(double amount) {
        setBalance(getBalance() + amount);
    }

    @Override
    public void withdraw(double amount) {
        if (amount > MAXIMAL_WITHDRAW || amount > getBalance()) {
            throw new MaximalWithdrawException("The amount of money you want to withdraw is " +
                amount + ". You've exceeded your daily withdrawal limit " + MAXIMAL_WITHDRAW);
        }
        setBalance(getBalance() - amount);
    }

	@Override
	public AccountType getTypedAccountType() {
		// TODO Auto-generated method stub
		return null;
	}
}