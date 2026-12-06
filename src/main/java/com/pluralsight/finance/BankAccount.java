package com.pluralsight.finance;

import com.pluralsight.Valuable;

public class BankAccount implements Valuable {
    private String name;
    private String accountNumber;
    private double balance;

    public BankAccount(String name, String accountNumber, double balance) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public void deposit(double amount) {
        this.balance += balance;
    }

    public void withdraw(double amount) {
        if (amount > this.balance) {
            this.balance -= this.balance;
        } else {
            this.balance -= amount;
        }
    }

    @Override
    public double getValue() {
        return this.balance;
    }
}
