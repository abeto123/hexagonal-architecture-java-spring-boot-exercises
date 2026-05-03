package com.banco.demo.domain.ports.out;

import com.banco.demo.domain.BankAccount;

//lo que el sistema necesita hacia afuera
//guarda datos

public interface AccountRepositoryPort {
    void save(BankAccount account);
    BankAccount findById(String accountId);
}
