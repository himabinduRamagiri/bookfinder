package com.bindu.bookfinder.gateway;

import com.bindu.bookfinder.domain.model.Book;

import java.util.ArrayList;
import java.util.List;

public class InMemoryBookGateway implements BookGateway{

    private List<Book> books = new ArrayList<>();

    public InMemoryBookGateway(){
        books.add(new Book("Wings of Fire", "APJ Abdul Kalam"));
        books.add(new Book("The Alchemist", "Paulo Coelho"));
        books.add(new Book("Atomic Habits", "James Clear"));
    }

    @Override
    public List<Book> getAllBooks(){
        return books;
    }

    @Override
    public void addBook(Book book){
        books.add(book);
    }

    @Override
    public void removeBook(Book book){
        books.remove(book);
    }

}
