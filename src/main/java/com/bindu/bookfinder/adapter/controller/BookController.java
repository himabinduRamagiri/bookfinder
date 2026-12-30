package com.bindu.bookfinder.adapter.controller;

import com.bindu.bookfinder.domain.model.Book;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class BookController {

    @GetMapping("/books")
    public List<Book> getBook(){
        List<Book> books = new ArrayList<>();
        books.add(new Book("Wings of Fire", "APJ Abdul Kalam"));
        books.add(new Book("Atomic Habits", "James Clear"));
        books.add(new Book("The Alchemist", "Paulo Coelho"));
        return books;

    }

}
