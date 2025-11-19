package com.shaanssoft.BookApplication.service;

import com.shaanssoft.BookApplication.entity.Book;
import com.shaanssoft.BookApplication.repository.BookRepository;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@Transactional
public class BookService {
    @Autowired
    BookRepository bookRepository;

    public Book addBook(Book book) {
        log.info("Add Book");
        if (isValidBook(book)) {
            return bookRepository.save(book);
        } else {
            throw new RuntimeException("Book Validation Failed");
        }

    }

    public Book getBookByTitle(String bookTitle) {
        log.info("Get Book by Title");
        return bookRepository.getBookByTitle(bookTitle);
    }

    public Book updateBook(Book book) {
        log.info("Update Book");
        if (isValidBook(book)) {
            return bookRepository.save(book);
        } else {
            throw new RuntimeException("Book Validation Failed");
        }
    }

    public Book getBookById(Integer bookId) {
        log.info("Get Book by ID");
        return bookRepository.getBookById(bookId);
    }

    public void deleteBook(Integer id) {
        log.info("Delete Book");
        bookRepository.deleteById(id);
    }

    private boolean isValidBook(Book book) {
        return ((book.getId() > 0) &&
                (! book.getTitle().isEmpty()) &&
                (! book.getAuthor().isEmpty())
        );
    }
}
