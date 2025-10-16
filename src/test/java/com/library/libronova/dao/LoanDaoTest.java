/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.library.libronova.dao;

import com.library.libronova.dao.impl.BookDaoImpl;
import com.library.libronova.dao.impl.LoanDaoImpl;
import com.library.libronova.dao.impl.MemberDaoImpl;
import com.library.libronova.model.Book;
import com.library.libronova.model.Loan;
import com.library.libronova.model.Member;
import com.library.libronova.utils.AppLogger;
import org.junit.jupiter.api.*;

import java.sql.Date;
import java.time.LocalDate;
import java.util.Optional;
import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.*;

public class LoanDaoTest {

    private LoanDao loanDao;
    private BookDao bookDao;
    private MemberDao memberDao;

    private Book book;
    private Member member;
    private static final Logger logger = AppLogger.getLogger(LoanDaoTest.class);
    

    @BeforeEach
    void setup() {
        logger.info("Iniciando LoanDaoTest");
        loanDao = new LoanDaoImpl();
        bookDao = new BookDaoImpl();
        memberDao = new MemberDaoImpl();

        book = new Book();
        book.setIsbn("555666777");
        book.setTitle("Libro para préstamo DAO");
        book.setAuthor("Autor DAO");
        book.setStock(2);
        bookDao.save(book);

        member = new Member();
        member.setName("Socio para préstamo DAO");
        member.setActive(true);
        memberDao.save(member);
        
        logger.info("Fin de test de ejemplo");
    }

    @Test
    void testSaveAndFindLoan() {
        logger.info("Inicio de test de ejemplo");
        Loan loan = new Loan();
        loan.setBook(book);
        loan.setMember(member);
        loan.setDateLoaned(Date.valueOf(LocalDate.now()));
        loan.setDateDue(Date.valueOf(LocalDate.now().plusDays(7)));
        loan.setReturned(false);

        assertTrue(loanDao.save(loan));

        Optional<Loan> found = loanDao.findById(loan.getId());
        assertTrue(found.isPresent());
        assertEquals(member.getName(), found.get().getMember().getName());

        assertTrue(loanDao.delete(loan.getId()));
        logger.info("Fin de test de ejemplo");
    }

    @AfterEach
    void tearDown() {
        logger.info("Inicio de test de ejemplo");
        bookDao.delete(book.getId());
        memberDao.delete(member.getId());
        logger.info("Fin de test de ejemplo");
    }
}
