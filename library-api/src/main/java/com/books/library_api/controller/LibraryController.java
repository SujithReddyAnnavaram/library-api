package com.books.library_api.controller;

import com.books.library_api.model.Book;
import com.books.library_api.model.service.BookServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class LibraryController {

    @Autowired
    private BookServiceImpl impl;

     @GetMapping("/booksList")
    public ResponseEntity<List<Book>> booksList() {
        List<Book> list=impl.getAllBooksList();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @PostMapping("/saveBook")
    public ResponseEntity<String> saveBook(@RequestBody Book book) {
         impl.saveBook(book);
         return new ResponseEntity<>("Book Registered",HttpStatus.CREATED);
    }

    @GetMapping("/searchBook/{id}")
    public ResponseEntity<Book> searchBook(@PathVariable("id") Integer bookId) {
        Book book= impl.getBookById(bookId);
         return new ResponseEntity<>(book,HttpStatus.OK);
    }

    @DeleteMapping("/deleteBook/{id}")
    public ResponseEntity<String> deleteBook(@PathVariable("id") Integer bookId) {
         impl.deleteBookById(bookId);
         return new ResponseEntity<>("Book Deleted",HttpStatus.NO_CONTENT);
    }

}
