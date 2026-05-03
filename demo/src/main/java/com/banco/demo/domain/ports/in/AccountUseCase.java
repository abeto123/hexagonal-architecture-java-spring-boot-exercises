package com.banco.demo.domain.ports.in;

import com.banco.demo.domain.BankAccount;

//acciones que el sistema ofrece

public interface AccountUseCase { // cualquier clase que implemente esto debe tener estos metodos || firma el metodo, debe existir esta accion
    BankAccount createAccount(String id, String owner, double initialAmount);
    void depositMoney(String accountId, double amount);
    void withdrawMoney(String accountId, double amount);
    double checkBalance(String accountId);
}
