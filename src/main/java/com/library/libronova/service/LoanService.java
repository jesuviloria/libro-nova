/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.library.libronova.service;

import com.library.libronova.exceptions.ServiceException;
import com.library.libronova.model.Loan;
import java.util.List;
import java.util.Optional;

public interface LoanService {
    List<Loan> findAll() throws ServiceException;
    Optional<Loan> findById(int id) throws ServiceException;
    void createLoan(Loan loan) throws ServiceException;
    void updateLoan(Loan loan) throws ServiceException;
    void deleteLoan(int id) throws ServiceException;
}
