package bankingAppProject.model;

import bankingAppProject.enums.AccountType;

public class PrivateBankAccount extends BankAccount {
    public PrivateBankAccount(String accountNumber, AccountOwner owner, Bank bank, double balance) {
        super(accountNumber, owner, bank, balance);
    }

    protected String getAccountType() {
        return "Private account";
    }

    @Override
    public AccountType getTypedAccountType() {
        return AccountType.PRIVATE;
    }
}