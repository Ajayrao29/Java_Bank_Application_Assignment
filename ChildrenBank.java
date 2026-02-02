package org.example.BankApp;

import java.util.HashMap;
import java.util.Map;

public class ChildrenBank implements BankService {
    private Map<String, Account> accounts;
    private int accountCounter;
    
    public ChildrenBank() {
        this.accounts = new HashMap<>();
        this.accountCounter = 1000;
    }
    
    @Override
    public Account createAccount(String childName, double withdrawalLimit) {
        String accountNumber = "CHILD" + (++accountCounter);
        Account account = new ChildAccount(accountNumber, childName, withdrawalLimit);
        accounts.put(accountNumber, account);
        return account;
    }
    
    @Override
    public Account findAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }
    
    @Override
    public boolean transferMoney(String fromAccount, String toAccount, double amount) {
        Account from = findAccount(fromAccount);
        Account to = findAccount(toAccount);
        
        if (from != null && to != null && from.withdraw(amount)) {
            to.deposit(amount);
            return true;
        }
        return false;
    }
}