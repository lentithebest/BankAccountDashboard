package bankingAppProject.controller;

import bankingAppProject.enums.AccountType;
import bankingAppProject.model.AccountOwner;
import bankingAppProject.model.Bank;

public abstract class AbstractAccount {
    private String accountNumber;
    private AccountOwner accountOwner;
    private Bank bank;
    private double balance;

    public AbstractAccount(String accountNumber, AccountOwner accountOwner, Bank bank, double balance) {
        this.accountNumber = accountNumber;
        this.accountOwner = accountOwner;
        this.bank = bank;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public AccountOwner getAccountOwner() {
        return accountOwner;
    }

    public Bank getBank() {
        return bank;
    }

    public double getBalance() {
        return balance;
    }

    protected void setBalance(double balance) {
        this.balance = balance;
    }

    public abstract void deposit(double amount);
    public abstract void withdraw(double amount);

    public abstract AccountType getTypedAccountType(); 
}