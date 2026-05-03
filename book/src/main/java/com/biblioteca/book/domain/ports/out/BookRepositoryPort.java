package com.biblioteca.book.domain.ports.out;

import com.biblioteca.book.domain.Book;

public interface BookRepositoryPort {
    void save(Book book);
    Book findByIsbn(String isbn);
}