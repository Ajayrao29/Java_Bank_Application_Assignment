package org.example.BankApp;

import java.util.Scanner;

public class ChildrenBankApp {
    private BankService bank;
    private Scanner scanner;
    
    public ChildrenBankApp() {
        this.bank = new ChildrenBank();
        this.scanner = new Scanner(System.in);
    }
    
    public void run() {
        System.out.println("=== Children's Bank Application ===");
        
        // Create sample accounts
        Account alice = bank.createAccount("Alice", 50.0);
        Account bob = bank.createAccount("Bob", 30.0);
        
        // Demo operations
        alice.deposit(100.0);
        bob.deposit(75.0);
        
        System.out.println("Account Created: " + alice.getAccountNumber() + " for Alice");
        System.out.println("Alice's Balance: $" + alice.getBalance());
        
        System.out.println("\nAccount Created: " + bob.getAccountNumber() + " for Bob");
        System.out.println("Bob's Balance: $" + bob.getBalance());
        
        // Test withdrawal with limit
        System.out.println("\nAlice tries to withdraw $60 (limit: $50): " + 
                          (alice.withdraw(60) ? "Success" : "Failed - Exceeds limit"));
        
        System.out.println("Alice tries to withdraw $40: " + 
                          (alice.withdraw(40) ? "Success" : "Failed"));
        
        System.out.println("Alice's Balance after withdrawal: $" + alice.getBalance());
        
        // Test transfer
        System.out.println("\nTransfer $20 from Alice to Bob: " + 
                          (bank.transferMoney(alice.getAccountNumber(), bob.getAccountNumber(), 20) ? 
                           "Success" : "Failed"));
        
        System.out.println("Final Balances:");
        System.out.println("Alice: $" + alice.getBalance());
        System.out.println("Bob: $" + bob.getBalance());
    }
    
    public static void main(String[] args) {
        new ChildrenBankApp().run();
    }
}
