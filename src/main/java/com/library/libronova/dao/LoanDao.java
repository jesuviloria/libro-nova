/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.library.libronova.dao;

import com.library.libronova.model.Loan;
import java.util.List;
import java.util.Optional;

public interface LoanDao {
    List<Loan> findAll();
    Optional<Loan> findById(int id);
    boolean save(Loan loan);
    boolean update(Loan loan);
    boolean delete(int id);
}
