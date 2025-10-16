/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.library.libronova.controller;

import com.library.libronova.exceptions.ServiceException;
import com.library.libronova.model.Book;
import com.library.libronova.service.BookService;
import com.library.libronova.service.impl.BookServiceImpl;
import java.util.List;

public class BookController {
    private BookService bookService = new BookServiceImpl();

    public List<Book> getAllBooks() throws ServiceException {
        return bookService.findAll();
    }

    public Book getBookById(int id) throws ServiceException {
        return bookService.findById(id).orElse(null);
    }

    public void addBook(Book book) throws ServiceException {
        bookService.createBook(book);
    }

    public void updateBook(Book book) throws ServiceException {
        bookService.updateBook(book);
    }

    public void deleteBook(int id) throws ServiceException {
        bookService.deleteBook(id);
    }
}