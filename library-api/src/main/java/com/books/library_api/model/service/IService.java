package com.books.library_api.model.service;

import com.books.library_api.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IService {
    public List<Book> getAllBooksList();
    public void saveBook(Book book);
    public Book getBookById(Integer id);
    public void deleteBookById(Integer id);
}
