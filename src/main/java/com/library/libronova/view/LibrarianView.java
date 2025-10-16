/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.library.libronova.view;

import com.library.libronova.controller.BookController;
import com.library.libronova.controller.LoanController;
import com.library.libronova.controller.MemberController;
import com.library.libronova.exceptions.ServiceException;
import com.library.libronova.model.Book;
import com.library.libronova.model.Loan;
import com.library.libronova.model.Member;
import com.library.libronova.model.User;
import com.library.libronova.utils.ExportCSV;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.io.IOException;
import java.sql.Date;
import java.util.List;

public class LibrarianView extends JFrame {
    private User user;

    private BookController bookController = new BookController();
    private MemberController memberController = new MemberController();
    private LoanController loanController = new LoanController();

    private DefaultTableModel bookModel;
    private JTable bookTable;

    private DefaultTableModel memberModel;
    private JTable memberTable;

    private DefaultTableModel loanModel;
    private JTable loanTable;

    public LibrarianView(User user) {
        this.user = user;
        setTitle("Panel Bibliotecario - Usuario: " + user.getUsername());
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JTabbedPane tabbedPane = new JTabbedPane();

        // Libros
        JPanel bookPanel = new JPanel(new BorderLayout());
        bookModel = new DefaultTableModel(new String[]{"ID", "ISBN", "Título", "Autor", "Stock"}, 0);
        bookTable = new JTable(bookModel);
        bookPanel.add(new JScrollPane(bookTable), BorderLayout.CENTER);

        JPanel bookButtons = new JPanel();
        JButton btnAddBook = new JButton("Agregar Libro");
        JButton btnEditBook = new JButton("Editar Libro");
        JButton btnDeleteBook = new JButton("Eliminar Libro");
        JButton btnLogout = new JButton("Logout");
        
        bookButtons.add(btnAddBook);
        bookButtons.add(btnEditBook);
        bookButtons.add(btnDeleteBook);
        bookButtons.add(btnLogout);
        bookPanel.add(bookButtons, BorderLayout.SOUTH);

        btnAddBook.addActionListener(e -> showBookForm(null));
        btnEditBook.addActionListener(e -> {
            int row = bookTable.getSelectedRow();
            if (row == -1) {
                showMessage("Seleccione un libro para editar", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int id = (int) bookModel.getValueAt(row, 0);
            try {
                Book book = bookController.getBookById(id);
                showBookForm(book);
            } catch (ServiceException ex) {
                showMessage("Error al cargar libro: " + ex.getMessage(), JOptionPane.ERROR_MESSAGE);
            }
        });
        btnDeleteBook.addActionListener(e -> {
            int row = bookTable.getSelectedRow();
            if (row == -1) {
                showMessage("Seleccione un libro para eliminar", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int id = (int) bookModel.getValueAt(row, 0);
            int confirm = JOptionPane.showConfirmDialog(this, "¿Eliminar libro seleccionado?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                try {
                    bookController.deleteBook(id);
                    loadBooks();
                } catch (ServiceException ex) {
                    showMessage("Error al eliminar libro: " + ex.getMessage(), JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        
        btnLogout.addActionListener(e -> {
            this.dispose(); // Cierra la ventana actual
            LoginView loginView = new LoginView();
            loginView.setVisible(true);
        });

        tabbedPane.addTab("Libros", bookPanel);

        // Miembros (Socios)
        JPanel memberPanel = new JPanel(new BorderLayout());
        memberModel = new DefaultTableModel(new String[]{"ID", "Nombre", "Activo"}, 0);
        memberTable = new JTable(memberModel);
        memberPanel.add(new JScrollPane(memberTable), BorderLayout.CENTER);

        JPanel memberButtons = new JPanel();
        JButton btnAddMember = new JButton("Agregar Socio");
        JButton btnEditMember = new JButton("Editar Socio");
        JButton btnDeleteMember = new JButton("Eliminar Socio");
        memberButtons.add(btnAddMember);
        memberButtons.add(btnEditMember);
        memberButtons.add(btnDeleteMember);
        memberPanel.add(memberButtons, BorderLayout.SOUTH);

        btnAddMember.addActionListener(e -> showMemberForm(null));
        btnEditMember.addActionListener(e -> {
            int row = memberTable.getSelectedRow();
            if(row == -1){
                showMessage("Seleccione un socio para editar", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int id = (int) memberModel.getValueAt(row, 0);
            try {
                Member member = memberController.getMemberById(id);
                showMemberForm(member);
            } catch (ServiceException ex){
                showMessage("Error al cargar socio: " + ex.getMessage(), JOptionPane.ERROR_MESSAGE);
            }
        });
        btnDeleteMember.addActionListener(e -> {
            int row = memberTable.getSelectedRow();
            if(row == -1){
                showMessage("Seleccione un socio para eliminar", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int id = (int) memberModel.getValueAt(row, 0);
            int confirm = JOptionPane.showConfirmDialog(this, "¿Eliminar socio seleccionado?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if(confirm == JOptionPane.YES_OPTION){
                try {
                    memberController.deleteMember(id);
                    loadMembers();
                } catch (ServiceException ex){
                    showMessage("Error al eliminar socio: " + ex.getMessage(), JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        tabbedPane.addTab("Socios", memberPanel);
        
         JButton btnExportMembers = new JButton("Exportar Socios a CSV");
        memberButtons.add(btnExportMembers);

        btnExportMembers.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            int option = fileChooser.showSaveDialog(this);
            if (option == JFileChooser.APPROVE_OPTION) {
                String path = fileChooser.getSelectedFile().getAbsolutePath();
                if (!path.toLowerCase().endsWith(".csv")) {
                    path += ".csv";
                }
                try {
                    ExportCSV.exportToCSV(memberTable, path);
                    JOptionPane.showMessageDialog(this, "Exportación exitosa: " + path);
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(this, "Error al exportar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Préstamos
        JPanel loanPanel = new JPanel(new BorderLayout());
        loanModel = new DefaultTableModel(new String[]{"ID", "Socio", "Libro", "Fecha préstamo", "Fecha devolución", "Devuelto"},0);
        loanTable = new JTable(loanModel);
        loanPanel.add(new JScrollPane(loanTable), BorderLayout.CENTER);

        JPanel loanButtons = new JPanel();
        JButton btnAddLoan = new JButton("Agregar Préstamo");
        JButton btnEditLoan = new JButton("Editar Préstamo");
        JButton btnDeleteLoan = new JButton("Eliminar Préstamo");
        loanButtons.add(btnAddLoan);
        loanButtons.add(btnEditLoan);
        loanButtons.add(btnDeleteLoan);
        loanPanel.add(loanButtons, BorderLayout.SOUTH);

        btnAddLoan.addActionListener(e -> showLoanForm(null));
        btnEditLoan.addActionListener(e -> {
            int row = loanTable.getSelectedRow();
            if(row == -1){
                showMessage("Seleccione un préstamo para editar", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int id = (int) loanModel.getValueAt(row, 0);
            try {
                Loan loan = loanController.getLoanById(id);
                showLoanForm(loan);
            } catch (ServiceException ex){
                showMessage("Error al cargar préstamo: " + ex.getMessage(), JOptionPane.ERROR_MESSAGE);
            }
        });
        btnDeleteLoan.addActionListener(e -> {
            int row = loanTable.getSelectedRow();
            if(row == -1){
                showMessage("Seleccione un préstamo para eliminar", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int id = (int) loanModel.getValueAt(row, 0);
            int confirm = JOptionPane.showConfirmDialog(this, "¿Eliminar préstamo seleccionado?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if(confirm == JOptionPane.YES_OPTION){
                try {
                    loanController.deleteLoan(id);
                    loadLoans();
                } catch (ServiceException ex){
                    showMessage("Error al eliminar préstamo: " + ex.getMessage(), JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        tabbedPane.addTab("Préstamos", loanPanel);
        
        JButton btnExportLoans = new JButton("Exportar Préstamos a CSV");
        loanButtons.add(btnExportLoans);

        btnExportLoans.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            int option = fileChooser.showSaveDialog(this);
            if (option == JFileChooser.APPROVE_OPTION) {
                String path = fileChooser.getSelectedFile().getAbsolutePath();
                if (!path.toLowerCase().endsWith(".csv")) {
                    path += ".csv";
                }
                try {
                    ExportCSV.exportToCSV(loanTable, path);
                    JOptionPane.showMessageDialog(this, "Exportación exitosa: " + path);
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(this, "Error al exportar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        add(tabbedPane);

        loadBooks();
        loadMembers();
        loadLoans();
    }

    private void loadBooks() {
        try {
            List<Book> books = bookController.getAllBooks();
            bookModel.setRowCount(0);
            for(Book b : books){
                bookModel.addRow(new Object[]{b.getId(), b.getIsbn(), b.getTitle(), b.getAuthor(), b.getStock()});
            }
        } catch (ServiceException e) {
            showMessage("Error al cargar libros: " + e.getMessage(), JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadMembers() {
        try {
            List<Member> members = memberController.getAllMembers();
            memberModel.setRowCount(0);
            for(Member m : members){
                memberModel.addRow(new Object[]{m.getId(), m.getName(), m.isActive()});
            }
        } catch (ServiceException e) {
            showMessage("Error al cargar socios: " + e.getMessage(), JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadLoans() {
        try {
            List<Loan> loans = loanController.getAllLoans();
            loanModel.setRowCount(0);
            for(Loan l : loans){
                loanModel.addRow(new Object[]{
                        l.getId(),
                        l.getMember().getName(),
                        l.getBook().getTitle(),
                        l.getDateLoaned(),
                        l.getDateDue(),
                        l.isReturned()
                });
            }
        } catch (ServiceException e) {
            showMessage("Error al cargar préstamos: " + e.getMessage(), JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showBookForm(Book bookToEdit) {
        JDialog dialog = new JDialog(this, bookToEdit == null ? "Agregar Libro" : "Editar Libro", true);
        dialog.setSize(400, 300);
        dialog.setLocationRelativeTo(this);

        JPanel formPanel = new JPanel(new GridLayout(5, 2, 10, 10));
        JTextField isbnField = new JTextField();
        JTextField titleField = new JTextField();
        JTextField authorField = new JTextField();
        JTextField stockField = new JTextField();

        if(bookToEdit != null){
            isbnField.setText(bookToEdit.getIsbn());
            titleField.setText(bookToEdit.getTitle());
            authorField.setText(bookToEdit.getAuthor());
            stockField.setText(String.valueOf(bookToEdit.getStock()));
        }

        formPanel.add(new JLabel("ISBN:"));
        formPanel.add(isbnField);
        formPanel.add(new JLabel("Título:"));
        formPanel.add(titleField);
        formPanel.add(new JLabel("Autor:"));
        formPanel.add(authorField);
        formPanel.add(new JLabel("Stock:"));
        formPanel.add(stockField);

        JButton btnSave = new JButton("Guardar");
        formPanel.add(new JLabel());
        formPanel.add(btnSave);

        dialog.add(formPanel);

        btnSave.addActionListener(e -> {
            String isbn = isbnField.getText().trim();
            String title = titleField.getText().trim();
            String author = authorField.getText().trim();
            String stockText = stockField.getText().trim();

            if(isbn.isEmpty() || title.isEmpty() || author.isEmpty() || stockText.isEmpty()){
                showMessage("Todos los campos son obligatorios", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int stock;
            try {
                stock = Integer.parseInt(stockText);
                if(stock < 0){
                    showMessage("El stock debe ser un número positivo", JOptionPane.WARNING_MESSAGE);
                    return;
                }
            } catch (NumberFormatException ex){
                showMessage("Stock debe ser un número entero", JOptionPane.WARNING_MESSAGE);
                return;
            }

            try {
                if(bookToEdit == null){
                    Book newBook = new Book();
                    newBook.setIsbn(isbn);
                    newBook.setTitle(title);
                    newBook.setAuthor(author);
                    newBook.setStock(stock);
                    bookController.addBook(newBook);
                } else {
                    bookToEdit.setIsbn(isbn);
                    bookToEdit.setTitle(title);
                    bookToEdit.setAuthor(author);
                    bookToEdit.setStock(stock);
                    bookController.updateBook(bookToEdit);
                }
                loadBooks();
                dialog.dispose();
            } catch (ServiceException ex){
                showMessage("Error al guardar libro: " + ex.getMessage(), JOptionPane.ERROR_MESSAGE);
            }
        });

        dialog.setVisible(true);
    }

    private void showMemberForm(Member memberToEdit){
        JDialog dialog = new JDialog(this, memberToEdit == null ? "Agregar Socio" : "Editar Socio", true);
        dialog.setSize(350, 200);
        dialog.setLocationRelativeTo(this);

        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        JTextField nameField = new JTextField();
        JCheckBox activeCheck = new JCheckBox("Activo");

        if(memberToEdit != null){
            nameField.setText(memberToEdit.getName());
            activeCheck.setSelected(memberToEdit.isActive());
        }

        formPanel.add(new JLabel("Nombre:"));
        formPanel.add(nameField);
        formPanel.add(new JLabel("Activo:"));
        formPanel.add(activeCheck);

        JButton btnSave = new JButton("Guardar");
        formPanel.add(new JLabel());
        formPanel.add(btnSave);

        dialog.add(formPanel);

        btnSave.addActionListener(e -> {
            String name = nameField.getText().trim();
            boolean active = activeCheck.isSelected();

            if(name.isEmpty()){
                showMessage("El nombre es obligatorio", JOptionPane.WARNING_MESSAGE);
                return;
            }

            try {
                if(memberToEdit == null){
                    Member newMember = new Member();
                    newMember.setName(name);
                    newMember.setActive(active);
                    memberController.addMember(newMember);
                } else {
                    memberToEdit.setName(name);
                    memberToEdit.setActive(active);
                    memberController.updateMember(memberToEdit);
                }
                loadMembers();
                dialog.dispose();
            } catch (ServiceException ex){
                showMessage("Error al guardar socio: " + ex.getMessage(), JOptionPane.ERROR_MESSAGE);
            }
        });

        dialog.setVisible(true);
    }

    private void showLoanForm(Loan loanToEdit){
        JDialog dialog = new JDialog(this, loanToEdit == null ? "Agregar Préstamo" : "Editar Préstamo", true);
        dialog.setSize(400, 350);
        dialog.setLocationRelativeTo(this);

        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 10));

        JComboBox<Member> memberCombo = new JComboBox<>();
        JComboBox<Book> bookCombo = new JComboBox<>();
        JTextField dateLoanedField = new JTextField();
        JTextField dateDueField = new JTextField();
        JCheckBox returnedCheck = new JCheckBox("Devuelto");

        try {
            List<Member> members = memberController.getAllMembers();
            for(Member m : members){ memberCombo.addItem(m); }

            List<Book> books = bookController.getAllBooks();
            for(Book b : books){ bookCombo.addItem(b); }
        } catch (ServiceException ex){
            showMessage("Error al cargar datos para préstamo: " + ex.getMessage(), JOptionPane.ERROR_MESSAGE);
        }

        if(loanToEdit != null){
            memberCombo.setSelectedItem(loanToEdit.getMember());
            bookCombo.setSelectedItem(loanToEdit.getBook());
            dateLoanedField.setText(loanToEdit.getDateLoaned().toString());
            dateDueField.setText(loanToEdit.getDateDue().toString());
            returnedCheck.setSelected(loanToEdit.isReturned());
        }

        formPanel.add(new JLabel("Socio:"));
        formPanel.add(memberCombo);
        formPanel.add(new JLabel("Libro:"));
        formPanel.add(bookCombo);
        formPanel.add(new JLabel("Fecha Préstamo (YYYY-MM-DD):"));
        formPanel.add(dateLoanedField);
        formPanel.add(new JLabel("Fecha Devolución (YYYY-MM-DD):"));
        formPanel.add(dateDueField);
        formPanel.add(new JLabel("Devuelto:"));
        formPanel.add(returnedCheck);

        JButton btnSave = new JButton("Guardar");
        formPanel.add(new JLabel());
        formPanel.add(btnSave);

        dialog.add(formPanel);

        btnSave.addActionListener(e -> {
            Member selectedMember = (Member) memberCombo.getSelectedItem();
            Book selectedBook = (Book) bookCombo.getSelectedItem();
            String dateLoanedStr = dateLoanedField.getText().trim();
            String dateDueStr = dateDueField.getText().trim();
            boolean returned = returnedCheck.isSelected();

            if(selectedMember == null || selectedBook == null || dateLoanedStr.isEmpty() || dateDueStr.isEmpty()){
                showMessage("Todos los campos son obligatorios", JOptionPane.WARNING_MESSAGE);
                return;
            }

            try {
                Date dateLoaned = Date.valueOf(dateLoanedStr);
                Date dateDue = Date.valueOf(dateDueStr);

                if(loanToEdit == null){
                    Loan newLoan = new Loan();
                    newLoan.setMember(selectedMember);
                    newLoan.setBook(selectedBook);
                    newLoan.setDateLoaned(dateLoaned);
                    newLoan.setDateDue(dateDue);
                    newLoan.setReturned(returned);
                    loanController.addLoan(newLoan);
                } else {
                    loanToEdit.setMember(selectedMember);
                    loanToEdit.setBook(selectedBook);
                    loanToEdit.setDateLoaned(dateLoaned);
                    loanToEdit.setDateDue(dateDue);
                    loanToEdit.setReturned(returned);
                    loanController.updateLoan(loanToEdit);
                }
                loadLoans();
                dialog.dispose();
            } catch (IllegalArgumentException ex){
                showMessage("Fecha inválida, formato esperado: YYYY-MM-DD", JOptionPane.WARNING_MESSAGE);
            } catch (ServiceException ex){
                showMessage("Error al guardar préstamo: " + ex.getMessage(), JOptionPane.ERROR_MESSAGE);
            }
        });

        dialog.setVisible(true);
    }

    private void showMessage(String message, int messageType){
        JOptionPane.showMessageDialog(this, message, "Biblioteca", messageType);
    }
    
    
}

