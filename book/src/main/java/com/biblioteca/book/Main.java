package com.biblioteca.book;

import com.biblioteca.book.domain.ports.in.BookUseCase;
import com.biblioteca.book.domain.ports.out.BookRepositoryPort;
import com.biblioteca.book.domain.services.BookService;
import com.biblioteca.book.infrastructure.adapters.in.LibraryController;
import com.biblioteca.book.infrastructure.adapters.out.inMemoryBookRepository;

public class Main {
    public static void main(String[] args){
        BookRepositoryPort db = new inMemoryBookRepository();
        BookUseCase app = new BookService(db);
        LibraryController webController = new LibraryController(app);

        System.out.println("--Iniciando Sistema---");
        app.registerBook("123", "El señor de los anillos", "Alberto Berrios");
        System.out.println("------------");

        webController.handleLendBookRequest("123");
        webController.handleLendBookRequest("123");

        webController.handleReturnBookRequest("123");
        webController.handleLendBookRequest("123");
    }
}
