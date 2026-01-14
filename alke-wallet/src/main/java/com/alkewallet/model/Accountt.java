package com.alkewallet.model;

public class Account {

    private double balance;
    private Currency currency;

    public Account(double balance, Currency currency) {
        this.balance = balance;
        this.currency = currency;
    }

    public double getBalance() {
        return balance;
    }

    public Currency getCurrency() {
        return currency;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount > balance) {
            throw new IllegalArgumentException("Saldo insuficiente");
        }
        balance -= amount;
    }

    public void setCurrency(Currency currency) {
        this.currency = currency;
    }
}
