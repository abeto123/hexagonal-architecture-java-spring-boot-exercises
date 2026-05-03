package com.biblioteca.book.domain.ports.in;

import com.biblioteca.book.domain.Book;

public interface BookUseCase {
    Book registerBook(String isbn, String title, String author);
    public void lendBook(String isbn);
    public void returnBook(String isbn);
}
