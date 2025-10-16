/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.library.libronova.view;

import com.library.libronova.controller.BookController;
import com.library.libronova.controller.LoanController;
import com.library.libronova.exceptions.ServiceException;
import com.library.libronova.model.Book;
import com.library.libronova.model.Loan;
import com.library.libronova.model.User;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class MemberView extends JFrame {

    private User user;
    private BookController bookController = new BookController();
    private LoanController loanController = new LoanController();

    private DefaultTableModel booksModel;
    private JTable booksTable;

    private DefaultTableModel loansModel;
    private JTable loansTable;

    public MemberView(User user) {
        this.user = user;
        setTitle("Panel Socio - Usuario: " + user.getUsername());
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JTabbedPane tabbedPane = new JTabbedPane();

        // Libros disponibles
        JPanel booksPanel = new JPanel(new BorderLayout());
        booksModel = new DefaultTableModel(new String[]{"ID", "ISBN", "Título", "Autor", "Stock"}, 0);
        booksTable = new JTable(booksModel);
        booksPanel.add(new JScrollPane(booksTable), BorderLayout.CENTER);
        tabbedPane.addTab("Libros Disponibles", booksPanel);

        // Préstamos del usuario
        JPanel loansPanel = new JPanel(new BorderLayout());
        loansModel = new DefaultTableModel(new String[]{"ID", "Título Libro", "Fecha Préstamo", "Fecha Devolución", "Devuelto"}, 0);
        loansTable = new JTable(loansModel);
        loansPanel.add(new JScrollPane(loansTable), BorderLayout.CENTER);
        tabbedPane.addTab("Mis Préstamos", loansPanel);

        add(tabbedPane);

        loadBooks();
        loadUserLoans();
    }

    private void loadBooks() {
        try {
            List<Book> books = bookController.getAllBooks();
            booksModel.setRowCount(0);
            for (Book b : books) {
                if (b.getStock() > 0) {
                    booksModel.addRow(new Object[]{b.getId(), b.getIsbn(), b.getTitle(), b.getAuthor(), b.getStock()});
                }
            }
        } catch (ServiceException e) {
            showMessage("Error al cargar libros: " + e.getMessage(), JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadUserLoans() {
        try {
            List<Loan> allLoans = loanController.getAllLoans();
            loansModel.setRowCount(0);

            for (Loan loan : allLoans) {
                if (loan.getMember() != null && loan.getMember().getName().equalsIgnoreCase(user.getUsername())) {
                    loansModel.addRow(new Object[]{
                            loan.getId(),
                            loan.getBook().getTitle(),
                            loan.getDateLoaned(),
                            loan.getDateDue(),
                            loan.isReturned() ? "Sí" : "No"
                    });
                }
            }
        } catch (ServiceException e) {
            showMessage("Error al cargar préstamos: " + e.getMessage(), JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showMessage(String message, int messageType) {
        JOptionPane.showMessageDialog(this, message, "Biblioteca", messageType);
    }
}

