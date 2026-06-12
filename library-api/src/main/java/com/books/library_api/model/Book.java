package com.books.library_api.model;

import jakarta.persistence.*;
import lombok.Data;


@Data
@Entity
@Table(name = "BookStore")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer bookId;
    private String bookName;
    private String bookAuthor;
    @Column(name = "isbn")
    private String ISBN;
}
