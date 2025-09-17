package bankingAppProject.model;

import bankingAppProject.enums.AccountType;

public class BusinessBankAccount extends BankAccount {
    public BusinessBankAccount(String accountNumber, AccountOwner owner, Bank bank, double balance) {
        super(accountNumber, owner, bank, balance);
    }

    protected String getAccountType() {
        return "Business account";
    }

    @Override
    public AccountType getTypedAccountType() {
        return AccountType.BUSINESS;
    }
}