package com.banco.demo.infrastructure.adapters.out;

import java.util.HashMap;
import java.util.Map;

import com.banco.demo.domain.BankAccount;
import com.banco.demo.domain.ports.out.AccountRepositoryPort;

public class InMemoryAccountRepository implements AccountRepositoryPort {
    private Map<String, BankAccount> database = new HashMap<>();

    @Override
    public void save(BankAccount account){
        database.put(account.getAccountId(), account);
        System.out.println("[DB] Cuenta guardada en base de datos: " + account.getAccountId());
    }

    @Override
    public BankAccount findById(String accountId){
        if(!database.containsKey(accountId)){
            throw new RuntimeException("Cuenta no encontrada en la base de datos");
        }
        return database.get(accountId);
    }
}
