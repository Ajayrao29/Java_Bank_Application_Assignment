package org.example.BankApp;

public class ChildAccount implements Account {
    private String accountNumber;
    private String childName;
    private double balance;
    private double withdrawalLimit;
    
    public ChildAccount(String accountNumber, String childName, double withdrawalLimit) {
        this.accountNumber = accountNumber;
        this.childName = childName;
        this.balance = 0.0;
        this.withdrawalLimit = withdrawalLimit;
    }
    
    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }
    
    @Override
    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= withdrawalLimit && amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }
    
    @Override
    public double getBalance() {
        return balance;
    }
    
    @Override
    public String getAccountNumber() {
        return accountNumber;
    }
    
    public String getChildName() {
        return childName;
    }
    
    public double getWithdrawalLimit() {
        return withdrawalLimit;
    }
}