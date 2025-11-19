package com.shaanssoft.BookApplication.repository;

import com.shaanssoft.BookApplication.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Integer> {
    public Book getBookByTitle(String title);

    public Book getBookById(Integer id);
}
