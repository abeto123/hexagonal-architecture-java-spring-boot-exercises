package com.banco.demo.domain.services;

import com.banco.demo.domain.BankAccount;
import com.banco.demo.domain.ports.in.AccountUseCase;
import com.banco.demo.domain.ports.out.AccountRepositoryPort;


// cumple el contrato de que puede hacer el sistema

public class AccountService implements AccountUseCase { //logica del negocia
    
    private final AccountRepositoryPort repository;

    public AccountService(AccountRepositoryPort repository){
        this.repository = repository; // alguien de afuera me da el repository
    }

    @Override //estoy reescribiendo un metodo que viene de una interfaz o clase padre || estoy cumpliendo un contrato
    public BankAccount createAccount(String id, String owner, double initialAmount){
        BankAccount newAccount = new BankAccount(id, owner, initialAmount);
        repository.save(newAccount);
        return newAccount;
    }

    @Override
    public void depositMoney(String accountId, double amount){
        BankAccount account = repository.findById(accountId);
        account.deposit(amount);
        repository.save(account);
    }

    @Override
    public void withdrawMoney(String accountId, double amount){
        BankAccount account = repository.findById(accountId);
        account.withdraw(amount);
        repository.save(account);
    }

    @Override
    public double checkBalance(String accountId){
        return repository.findById(accountId).getBalance();
    }

}
