package com.books.library_api.repo;
import com.books.library_api.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IRepo extends JpaRepository<Book, Integer> {
}
