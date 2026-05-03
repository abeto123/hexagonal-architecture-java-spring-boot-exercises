package com.biblioteca.book.domain.services;

import com.biblioteca.book.domain.Book;
import com.biblioteca.book.domain.ports.in.BookUseCase;
import com.biblioteca.book.domain.ports.out.BookRepositoryPort;

public class BookService implements BookUseCase {
    private final BookRepositoryPort repository;

    public BookService(BookRepositoryPort repository){
        this.repository = repository;
    }

    @Override
    public Book registerBook(String isbn, String title, String author){
        Book newBook = new Book(isbn, title, author);
        repository.save(newBook);
        return newBook;
    }

    @Override
    public void lendBook(String isbn){
        Book book = repository.findByIsbn(isbn);
        book.lend();
        repository.save(book);
    }

    @Override
    public void returnBook(String isbn){
        Book book = repository.findByIsbn(isbn);
        book.returm();
        repository.save(book);
    }
}
