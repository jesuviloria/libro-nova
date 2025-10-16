/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.library.libronova.controller;

import com.library.libronova.exceptions.ServiceException;
import com.library.libronova.model.Loan;
import com.library.libronova.service.LoanService;
import com.library.libronova.service.impl.LoanServiceImpl;
import java.util.List;

public class LoanController {
    private LoanService loanService = new LoanServiceImpl();

    public List<Loan> getAllLoans() throws ServiceException {
        return loanService.findAll();
    }

    public Loan getLoanById(int id) throws ServiceException {
        return loanService.findById(id).orElse(null);
    }

    public void addLoan(Loan loan) throws ServiceException {
        loanService.createLoan(loan);
    }

    public void updateLoan(Loan loan) throws ServiceException {
        loanService.updateLoan(loan);
    }

    public void deleteLoan(int id) throws ServiceException {
        loanService.deleteLoan(id);
    }
}

