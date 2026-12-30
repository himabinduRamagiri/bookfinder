package com.bindu.bookfinder.adapter.controller;

import com.bindu.bookfinder.domain.model.Book;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BookController {

    @GetMapping("/books")
    public Book getBook(){
        return new Book("Wings of Fire", "APJ Abdul Kalam");
        //return new Book("Wings of Fire");
    }

}
