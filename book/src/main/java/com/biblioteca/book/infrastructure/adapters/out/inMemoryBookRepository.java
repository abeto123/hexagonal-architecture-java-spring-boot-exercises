package com.biblioteca.book.infrastructure.adapters.out;

import java.util.HashMap;
import java.util.Map;

import com.biblioteca.book.domain.Book;
import com.biblioteca.book.domain.ports.out.BookRepositoryPort;

public class inMemoryBookRepository implements BookRepositoryPort{
    private Map<String, Book> database = new HashMap<>();

    @Override
    public void save(Book book){
        database.put(book.getIsbn(), book);
        System.out.println("[DB] Cuenta guarda en base de datos: " + book.getIsbn());

    }

    @Override
    public Book findByIsbn(String isbn){
        if (!database.containsKey(isbn)) {
            throw new RuntimeException("Cuenta no encontrada en la base de datos");
        }
        return database.get(isbn);
    }
}
