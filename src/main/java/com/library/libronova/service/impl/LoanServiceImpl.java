/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.library.libronova.service.impl;

import com.library.libronova.dao.LoanDao;
import com.library.libronova.dao.impl.LoanDaoImpl;
import com.library.libronova.exceptions.ServiceException;
import com.library.libronova.model.Loan;
import com.library.libronova.service.LoanService;
import java.util.List;
import java.util.Optional;

public class LoanServiceImpl implements LoanService {

    private LoanDao loanDao = new LoanDaoImpl();

    @Override
    public List<Loan> findAll() throws ServiceException {
        return loanDao.findAll();
    }

    @Override
    public Optional<Loan> findById(int id) throws ServiceException {
        return loanDao.findById(id);
    }

    @Override
    public void createLoan(Loan loan) throws ServiceException {
        if (loan == null) throw new ServiceException("Préstamo no puede ser nulo");
        if (loan.getMember() == null || loan.getMember().getId() <= 0) {
            throw new ServiceException("Socio inválido para préstamo");
        }
        if (loan.getBook() == null || loan.getBook().getId() <= 0) {
            throw new ServiceException("Libro inválido para préstamo");
        }
        if (loan.getDateLoaned() == null) {
            throw new ServiceException("Fecha de préstamo obligatoria");
        }
        if (loan.getDateDue() == null) {
            throw new ServiceException("Fecha de devolución obligatoria");
        }
        // Validar stock disponible, socio activo o no devueltos anteriores podría añadirse aquí
        boolean saved = loanDao.save(loan);
        if (!saved) throw new ServiceException("Error al guardar el préstamo");
    }

    @Override
    public void updateLoan(Loan loan) throws ServiceException {
        if (loan == null || loan.getId() <= 0) throw new ServiceException("Préstamo inválido");
        boolean updated = loanDao.update(loan);
        if (!updated) throw new ServiceException("Error al actualizar el préstamo");
    }

    @Override
    public void deleteLoan(int id) throws ServiceException {
        if (id <= 0) throw new ServiceException("ID inválido");
        boolean deleted = loanDao.delete(id);
        if (!deleted) throw new ServiceException("Error al eliminar el préstamo");
    }
}