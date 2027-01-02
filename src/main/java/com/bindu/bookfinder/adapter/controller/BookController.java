package com.bindu.bookfinder.adapter.controller;
import com.bindu.bookfinder.gateway.InMemoryBookGateway;
import com.bindu.bookfinder.gateway.BookGateway;

import com.bindu.bookfinder.domain.model.Book;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class BookController {

    private BookGateway bookGateway = new InMemoryBookGateway();

    @GetMapping("/books")
    public List<Book> getBooks(){
        return bookGateway.getAllBooks();
    }

    @GetMapping("/books/search")
    public List<Book> searchBooks(@RequestParam String title){
        List<Book> result = new ArrayList<>();
        for(Book book: bookGateway.getAllBooks()){
            if(book.title.contains(title)){
                result.add(book);
            }
        }
      return result;
    }

    @PostMapping("/books")
    public Book addBook(@RequestBody Book book){
        bookGateway.addBook(book);
        return book;
    }

    @PutMapping("/books/{title}")
    public Book updateBook(@PathVariable String title, @RequestBody Book updatedbook){
        for(Book book: bookGateway.getAllBooks()){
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
        for(Book book: bookGateway.getAllBooks()){
            if(book.title.equals(title)){
                found = book;
            }
        }
        bookGateway.removeBook(found);
        return found;
    }

    @DeleteMapping("/books/delete-by-author/{author}")
    public Book deleteBookByAuthorName(@PathVariable String author){
        Book found = null;
        for(Book book: bookGateway.getAllBooks()){
            if(book.author.equals(author)){
                found = book;
            }
        }
        bookGateway.removeBook(found);
        return found;
    }
}
