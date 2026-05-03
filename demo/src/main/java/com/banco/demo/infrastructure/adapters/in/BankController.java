package com.banco.demo.infrastructure.adapters.in;

import com.banco.demo.domain.ports.in.AccountUseCase;

public class BankController {
    private final AccountUseCase useCase;

    public BankController(AccountUseCase useCase){
        this.useCase = useCase;
    }

    public void handleWithdrawRequest(String accountId, double amount){
        System.out.println(">>>Peticion web recibida : Retirar $" + amount + " de la cuenta" + accountId);

        try {
            useCase.withdrawMoney(accountId, amount);
            System.out.println("<<< Exito retiro completado: Nuevo saldo: $" + useCase.checkBalance(accountId));    
        } catch (Exception e) {
            System.out.println("<<<Error HTTP 400: " + e.getMessage());
        }

        System.out.println("---------------------------");
    }
}
