/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.library.libronova.service;

import com.google.protobuf.ServiceException;
import com.library.libronova.model.Book;
import com.library.libronova.model.Loan;
import com.library.libronova.model.Member;
import com.library.libronova.service.impl.BookServiceImpl;
import com.library.libronova.service.impl.LoanServiceImpl;
import com.library.libronova.service.impl.MemberServiceImpl;
import com.library.libronova.utils.AppLogger;
import java.sql.Date;
import java.time.LocalDate;
import java.util.logging.Logger;
import org.junit.jupiter.api.AfterEach;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class LoanServiceTest {

    private LoanService loanService;
    private BookService bookService;
    private MemberService memberService;

    private Book book;
    private Member member;
    
    private static final Logger logger = AppLogger.getLogger(LoanServiceTest.class);

    @BeforeEach
    void setup() throws ServiceException, com.library.libronova.exceptions.ServiceException {
        logger.info("Iniciando LoanServiceTest");
        loanService = new LoanServiceImpl();
        bookService = new BookServiceImpl();
        memberService = new MemberServiceImpl();

        // Crear datos necesarios para préstamo
        book = new Book();
        book.setIsbn("9999999999");
        book.setTitle("Libro Prueba Préstamo");
        book.setAuthor("Autor Prueba");
        book.setStock(1);
        bookService.createBook(book);

        member = new Member();
        member.setName("Miembro prueba préstamo");
        member.setActive(true);
        memberService.createMember(member);
        logger.info("Fin de test de ejemplo");
        
    }

    @Test
    void testCreateLoan() throws ServiceException, com.library.libronova.exceptions.ServiceException {
         logger.info("Inicio de test de ejemplo");
        Loan loan = new Loan();
        loan.setBook(book);
        loan.setMember(member);
        loan.setDateLoaned(Date.valueOf(LocalDate.now()));
        loan.setDateDue(Date.valueOf(LocalDate.now().plusDays(7)));
        loan.setReturned(false);

        loanService.createLoan(loan);

        assertNotNull(loanService.findById(loan.getId()).orElse(null));
         logger.info("Fin de test de ejemplo");
    }

    @AfterEach
    void teardown() throws ServiceException, com.library.libronova.exceptions.ServiceException {
         logger.info("Inicio de test de ejemplo");
        loanService.deleteLoan(loanService.findAll().stream()
                .filter(l -> l.getBook().getId() == book.getId() && l.getMember().getId() == member.getId())
                .map(l -> l.getId()).findFirst().orElse(-1));
        bookService.deleteBook(book.getId());
        memberService.deleteMember(member.getId());
         logger.info("Fin de test de ejemplo");
    }
}