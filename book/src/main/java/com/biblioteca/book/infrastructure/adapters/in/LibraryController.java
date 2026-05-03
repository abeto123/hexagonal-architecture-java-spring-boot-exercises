package com.biblioteca.book.infrastructure.adapters.in;

//import com.biblioteca.book.domain.Book;
import com.biblioteca.book.domain.ports.in.BookUseCase;

public class LibraryController {
    private final BookUseCase useCase;

    public LibraryController(BookUseCase useCase){
        this.useCase = useCase;
    }

    public void handleRegisterBookRequest(String isbn, String title, String author){
        System.out.println(">>>Peticion recibida: Agregando el libro " + isbn + ", " + title + ", "  + author + " a la biblioteca");

        try {
            useCase.registerBook(isbn, title, author);
            System.out.println(">>>Insercion completada con exito "); 
        } catch (Exception e) {
            System.out.println("<<<Error http 400: " + e.getMessage());
        }

        System.out.println("--------------------");
    }

    public void handleLendBookRequest(String isbn){
        
        System.out.println(">>>Peticion recibida: Prestando el libro: " + isbn);

        try {
            useCase.lendBook(isbn);
            System.out.println(">>>Libro prestado con exito");
        } catch (Exception e) {
            System.out.println("<<<Erro http 400: " + e.getMessage());
        }

        System.out.println("--------------------");
    }

    public void handleReturnBookRequest(String isbn){
        
        System.out.println(">>>Peticion recibida: Devolver libro: " + isbn);

        try {
            useCase.returnBook(isbn);
            System.out.println(">>>Libro devuelto con exito") ;
        } catch (Exception e) {
            System.out.println("<<<Erro http 400: " + e.getMessage());
        }

        System.out.println("--------------------");
    }
}
