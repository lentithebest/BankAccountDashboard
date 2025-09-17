package bankingAppProject.model;

import bankingAppProject.enums.AccountType;

public class StudentBankAccount extends BankAccount {
    public StudentBankAccount(String accountNumber, AccountOwner owner, Bank bank, double balance) {
        super(accountNumber, owner, bank, balance);
    }

    protected String getAccountType() {
        return "Student account";
    }

    @Override
    public AccountType getTypedAccountType() {
        return AccountType.STUDENT;
    }
}