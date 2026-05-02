package com.banco.demo.domain;

public class BankAccount {
    private String accountId;
    private String ownerName;
    private double balance;

    public BankAccount(String accountId, String ownerName, double balance){
        this.accountId = accountId;
        this.ownerName = ownerName;
        this.balance = balance;
    }

    public void deposit(double amount){
        if (amount <= 0) {
            throw new IllegalArgumentException("El deposito deber ser mayor a 0");
        }
        else{
            this.balance += amount;
        }
    }

    public void withdraw(double amount){
        if (amount > this.balance) {
            throw new IllegalStateException("Fondos insuficientes. saldo actual: $" + this.balance);
        }
        else{
            this.balance -= amount;
        }
    }

    public String getAccountId() {
        return accountId;
    }

    public void setAccountId(String accountId) {
        this.accountId = accountId;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    
}
