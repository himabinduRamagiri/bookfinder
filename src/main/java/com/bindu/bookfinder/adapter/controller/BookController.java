package com.bindu.bookfinder.adapter.controller;

import com.bindu.bookfinder.domain.model.Book;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class BookController {

    private List<Book> books = new ArrayList<>();

    public BookController(){
        books.add(new Book("Wings of Fire", "APJ Abdul Kalam"));
        books.add(new Book("Atomic Habits", "James Clear"));
        books.add(new Book("The Alchemist", "Paulo Coelho"));
    }

    @GetMapping("/books")
    public List<Book> getBooks(){
        return books;
    }

    @GetMapping("/books/search")
    public List<Book> searchBooks(@RequestParam String title){
        List<Book> result = new ArrayList<>();
        for(Book book: books){
            if(book.title.contains(title)){
                result.add(book);
            }
        }
      return result;
    }

    @PostMapping("/books")
    public Book addBook(@RequestBody Book book){
        books.add(book);
        return book;
    }

    @PutMapping("/books/{title}")
    public Book updateBook(@PathVariable String title, @RequestBody Book updatedbook){
        for(Book book: books){
            if(book.title.equals(title)){
                book.title=updatedbook.title;
                book.author=updatedbook.author;
                return book;
            }
        }
        return null;
    }

    @DeleteMapping("/books/delete-by-title/{title}")
    public Book deleteBook(@PathVariable String title){
        Book found = null;
        for(Book book: books){
            if(book.title.equals(title)){
                found = book;
            }
        }
        books.remove(found);
        return found;
    }

    @DeleteMapping("/books/delete-by-author/{author}")
    public Book deleteBookByAuthorName(@PathVariable String author){
        Book found = null;
        for(Book book: books){
            if(book.author.equals(author)){
                found = book;
            }
        }
        books.remove(found);
        return found;
    }
}
