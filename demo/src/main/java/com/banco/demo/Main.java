package com.banco.demo;

import com.banco.demo.domain.BankAccount;
import com.banco.demo.domain.in.AccountUseCase;
import com.banco.demo.domain.out.AccountRepositoryPort;
import com.banco.demo.domain.services.AccountService;
import com.banco.demo.infrastructure.adapters.in.BankController;
import com.banco.demo.infrastructure.adapters.out.InMemoryAccountRepository;

public class Main {
    
    public static void main(String[] args){
        AccountRepositoryPort db = new InMemoryAccountRepository();
        AccountUseCase app = new AccountService(db);
        BankController webController = new BankController(app);

        System.out.println("---Iniciando sistema ---");
        app.createAccount("123", "Alberto Barrios ", 500);
        System.out.println("-----------");

        webController.handleWithdrawRequest("123", 100);
        webController.handleWithdrawRequest("123", 1000);
    }
}


// src/main/java/com/example/banco/
// ├── domain/
// │   ├── BankAccount.java                   (Entidad con reglas)
// │   ├── ports/
// │   │   ├── in/AccountUseCase.java         (Lo que el usuario puede hacer)
// │   │   └── out/AccountRepositoryPort.java (Lo que necesitamos de la base de datos)
// │   └── services/AccountService.java       (El orquestador)
// ├── infrastructure/
// │   └── adapters/
// │       ├── in/BankController.java         (Simula la web o cajero automático)
// │       └── out/InMemoryAccountRepository.java (Simula MySQL/Oracle)
// └── Main.java