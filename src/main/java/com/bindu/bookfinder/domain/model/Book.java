package com.bindu.bookfinder.domain.model;

public class Book {
    public String title;
    public String author;

    public Book(){

    }

    public Book(String title){
        this.title=title;
        this.author="Unknown";
    }

    public Book(String title, String author){
        this.title=title;
        this.author=author;
    }

}

