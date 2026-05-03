package com.biblioteca.book;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BookApplication {

	public static void main(String[] args) {
		SpringApplication.run(BookApplication.class, args);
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