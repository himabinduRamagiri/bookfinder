package com.bindu.bookfinder.gateway;

import com.bindu.bookfinder.domain.model.Book;

import java.util.List;

public interface BookGateway {
    List<Book> getAllBooks();

    void addBook(Book book);

    void removeBook(Book book);

}
