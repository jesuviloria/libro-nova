/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.library.libronova.dao;

import com.library.libronova.model.Book;
import java.util.List;
import java.util.Optional;

public interface BookDao {
    List<Book> findAll();
    Optional<Book> findById(int id);
    Optional<Book> findByIsbn(String isbn);
    boolean save(Book book);
    boolean update(Book book);
    boolean delete(int id);
}
