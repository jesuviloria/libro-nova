/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.library.libronova.dao;

import com.library.libronova.dao.impl.BookDaoImpl;
import com.library.libronova.model.Book;
import com.library.libronova.utils.AppLogger;
import org.junit.jupiter.api.*;

import java.util.Optional;
import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.*;

public class BookDaoTest {

    private BookDao bookDao;
    
    private static final Logger logger = AppLogger.getLogger(BookDaoTest.class);

    @BeforeEach
    void setup(){
        logger.info("Iniciando BookDaoTest");
        bookDao = new BookDaoImpl();
        logger.info("Fin de test de ejemplo");
    }

    @Test
    void testSaveAndFind() {
        logger.info("Inicio de test de ejemplo");
        Book book = new Book();
        book.setIsbn("111222333");
        book.setTitle("Libro prueba DAO");
        book.setAuthor("Autor DAO");
        book.setStock(10);

        assertTrue(bookDao.save(book));

        Optional<Book> found = bookDao.findByIsbn("111222333");
        assertTrue(found.isPresent());
        assertEquals("Libro prueba DAO", found.get().getTitle());

        assertTrue(bookDao.delete(found.get().getId()));
        logger.info("Fin de test de ejemplo");
    }
}