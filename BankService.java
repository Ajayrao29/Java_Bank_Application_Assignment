package org.example.BankApp;

public interface BankService {
    Account createAccount(String childName, double withdrawalLimit);
    Account findAccount(String accountNumber);
    boolean transferMoney(String fromAccount, String toAccount, double amount);
}