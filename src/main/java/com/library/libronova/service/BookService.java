/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.library.libronova.service;


import com.library.libronova.exceptions.ServiceException;
import com.library.libronova.model.Book;
import java.util.List;
import java.util.Optional;

public interface BookService {
    List<Book> findAll() throws ServiceException;
    Optional<Book> findById(int id) throws ServiceException;
    Optional<Book> findByIsbn(String isbn) throws ServiceException;
    void createBook(Book book) throws ServiceException;
    void updateBook(Book book) throws ServiceException;
    void deleteBook(int id) throws ServiceException;
}