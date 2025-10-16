/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.library.libronova.service;

import com.google.protobuf.ServiceException;
import com.library.libronova.model.Book;
import com.library.libronova.service.impl.BookServiceImpl;
import com.library.libronova.utils.AppLogger;
import java.util.logging.Logger;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BookServiceTest {

    private BookService bookService;
    
    private static final Logger logger = AppLogger.getLogger(BookServiceTest.class);

    @BeforeEach
    void setup() {
        logger.info("Iniciando BookServiceTest");
        bookService = new BookServiceImpl();
        logger.info("Fin de test de ejemplo");
    }

    @Test
    void testCreateAndFindBook() throws ServiceException, com.library.libronova.exceptions.ServiceException {
        logger.info("Inicio de test de ejemplo");
        Book book = new Book();
        book.setIsbn("1234567890");
        book.setTitle("Prueba Libro");
        book.setAuthor("Autor Prueba");
        book.setStock(5);

        bookService.createBook(book);
        Book foundBook = bookService.findByIsbn("1234567890").orElse(null);
        assertNotNull(foundBook);
        assertEquals("Prueba Libro", foundBook.getTitle());

        bookService.deleteBook(foundBook.getId());
        logger.info("Fin de test de ejemplo");
    }

}
