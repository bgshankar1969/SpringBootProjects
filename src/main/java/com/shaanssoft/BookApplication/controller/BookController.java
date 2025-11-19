package com.shaanssoft.BookApplication.controller;

import com.shaanssoft.BookApplication.entity.Book;
import com.shaanssoft.BookApplication.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/book/v1")
public class BookController {
    private final BookService bookService;

    @Autowired
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping("/getBookByTitle/{bookTitle}")
    public ResponseEntity<Book> getBookByTitle(@PathVariable String bookTitle){
        Book found = bookService.getBookByTitle(bookTitle);
        return ResponseEntity.ok(found);
    }

    @GetMapping("/getBookById/{bookId}")
    public ResponseEntity<Book> getBookById(@PathVariable Integer bookId){
        Book found = bookService.getBookById(bookId);
        return ResponseEntity.ok(found);
    }


    @PostMapping("/addBook")
    public ResponseEntity<Book> addBook(@RequestBody Book book) {
        Book saved = bookService.addBook(book);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/updateBook")
    public ResponseEntity<Book> updateBook(@RequestBody Book book) {
        Book saved = bookService.updateBook(book);
        return ResponseEntity.ok(saved);
    }

    @DeleteMapping("/deleteBook/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Integer id) {
        bookService.deleteBook(id);
        return ResponseEntity.ok().build();
    }


}
