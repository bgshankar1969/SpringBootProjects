package com.shaanssoft.BookApplication.service;

import com.shaanssoft.BookApplication.entity.Book;
import com.shaanssoft.BookApplication.repository.BookRepository;
import jakarta.el.MethodNotFoundException;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.internal.stubbing.answers.DoesNothing;
import org.mockito.junit.jupiter.MockitoExtension;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class BookServiceTest {
    @Mock
    BookRepository bookRepository;
    @InjectMocks
    BookService bookService;

    @BeforeAll
    public static void init() {
        System.out.println("Before all");
    }

    @BeforeEach
    public void initForEachTest() {
        System.out.println("Before each Test");
    }

    @AfterEach
    public void testCleanup() {
        System.out.println("After each Test");
    }

    @AfterAll
    public static void classCleanup() {
        System.out.println("After All");
    }

    @Test
    void addBookShouldAddaBook() {
        //data preparation
        Book book = new Book(1,"Harry Potter", "Rowling","Fantasy");

        //mocking calls
        Mockito.when(bookRepository.save(book)).thenReturn(book);

        //calling actual method
        Book addedBook = bookService.addBook(book);

        //assertions
        Assertions.assertNotNull(addedBook);
        Assertions.assertEquals(book.getId(), addedBook.getId());
        Assertions.assertEquals(book.getTitle(), addedBook.getTitle());

        //final
        System.out.println("--->Add Book");
    }

    @Test
    void addBookShouldThrowExceptionOnInvalidBook() {
        //data preparation
        //invalid book
        Book book = new Book(1,"", "","");

        //assertions
        RuntimeException re =  Assertions.assertThrows(RuntimeException.class, ()->bookService.addBook(book));

        Assertions.assertEquals("Book Validation Failed", re.getMessage());
        Mockito.verify(bookRepository, Mockito.never()).save(Mockito.any(Book.class)) ;

        //final
        System.out.println("--->Add Invalid Book");
    }

    @Test
    void dummyTest() {
        System.out.println("--->Dummy Test");
    }

    @Test
    void deleteBookShouldDeleteBook() {
        //data

        //Mockito
        Mockito.doNothing().when(bookRepository).deleteById(1);

        //call method
        bookService.deleteBook(1);

        //assert
        Mockito.verify(bookRepository, Mockito.times(1)).deleteById(1);
        System.out.println("--->Delete Book");
    }

    @Test
    void validateBookValidTest() throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        Book validBook = new Book(1, "John", "Doe", "Gen");

        Method validateBookMethod = BookService.class.getDeclaredMethod("isValidBook", Book.class);
        validateBookMethod.setAccessible(true);

        boolean isValidBook = (boolean) validateBookMethod.invoke(bookService, validBook);
        Assertions.assertTrue(isValidBook);
    }

    @Test
    void validateBookInvalidTest() throws NoSuchMethodException, InvocationTargetException, IllegalAccessException {
        Book invalidBook = new Book(1, "", "", "Gen");

        Method validateBookMethod = BookService.class.getDeclaredMethod("isValidBook", Book.class);
        validateBookMethod.setAccessible(true);

        boolean isValidBook = (boolean) validateBookMethod.invoke(bookService, invalidBook);
        Assertions.assertFalse(isValidBook);

    }


}