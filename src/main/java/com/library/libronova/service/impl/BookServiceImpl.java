/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.library.libronova.service.impl;

import com.library.libronova.dao.BookDao;
import com.library.libronova.dao.impl.BookDaoImpl;
import com.library.libronova.exceptions.ServiceException;
import com.library.libronova.model.Book;
import com.library.libronova.service.BookService;
import java.util.List;
import java.util.Optional;

public class BookServiceImpl implements BookService {

    private BookDao bookDao = new BookDaoImpl();

    @Override
    public List<Book> findAll() throws ServiceException {
        return bookDao.findAll();
    }

    @Override
    public Optional<Book> findById(int id) throws ServiceException {
        return bookDao.findById(id);
    }

    @Override
    public Optional<Book> findByIsbn(String isbn) throws ServiceException {
        if (isbn == null || isbn.isBlank()) {
            throw new ServiceException("ISBN no puede estar vacío");
        }
        return bookDao.findByIsbn(isbn);
    }

    @Override
    public void createBook(Book book) throws ServiceException {
        if (book == null) throw new ServiceException("El libro no puede ser nulo");
        if (book.getIsbn() == null || book.getIsbn().isBlank()) {
            throw new ServiceException("ISBN es obligatorio");
        }
        if (book.getTitle() == null || book.getTitle().isBlank()) {
            throw new ServiceException("Título es obligatorio");
        }
        if (book.getAuthor() == null || book.getAuthor().isBlank()) {
            throw new ServiceException("Autor es obligatorio");
        }
        if (book.getStock() < 0) {
            throw new ServiceException("Stock no puede ser negativo");
        }
        Optional<Book> existing = bookDao.findByIsbn(book.getIsbn());
        if (existing.isPresent()) {
            throw new ServiceException("Ya existe un libro con ese ISBN");
        }
        boolean saved = bookDao.save(book);
        if (!saved) {
            throw new ServiceException("Error al guardar el libro");
        }
    }

    @Override
    public void updateBook(Book book) throws ServiceException {
        if (book == null || book.getId() <= 0) throw new ServiceException("Libro inválido");
        boolean updated = bookDao.update(book);
        if (!updated) throw new ServiceException("Error al actualizar el libro");
    }

    @Override
    public void deleteBook(int id) throws ServiceException {
        if (id <= 0) throw new ServiceException("ID inválido");
        boolean deleted = bookDao.delete(id);
        if (!deleted) throw new ServiceException("Error al eliminar el libro");
    }
}
