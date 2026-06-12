package com.books.library_api.model.service;

import com.books.library_api.model.Book;
import com.books.library_api.repo.IRepo;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;


@org.springframework.stereotype.Service
public class BookServiceImpl implements IService{

    @Autowired
    private IRepo repo;

    @Override
    public List<Book> getAllBooksList() {
        return repo.findAll();
    }

    @Override
    public void saveBook(Book book) {
       repo.save(book);
    }

    @Override
    public Book getBookById(Integer id) {
        return repo.findById(id).orElse(null);

    }

    @Override
    public void deleteBookById(Integer id) {
       repo.deleteById(id);
    }
}
