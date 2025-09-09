package org.example;

public class SavingsAccount {
    double balance;

    public SavingsAccount(double balance) {
        this.balance = balance;
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
//            balance -= 1;
            System.out.println(amount +" debited from your account");
            System.out.println("Avl Balance = "+balance);
        }
        else System.out.println("Insufficient balance!");
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println(amount +" credited to your account");
        System.out.println("Avl Balance = "+balance);
    }

    public double showBalance() {
        return balance;
    }
}
