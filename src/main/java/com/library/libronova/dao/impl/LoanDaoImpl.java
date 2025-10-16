/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.library.libronova.dao.impl;

import com.library.libronova.config.ConnectionFactory;
import com.library.libronova.dao.LoanDao;
import com.library.libronova.model.Loan;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class LoanDaoImpl implements LoanDao {

    private MemberDaoImpl memberDao = new MemberDaoImpl();
    private BookDaoImpl bookDao = new BookDaoImpl();

    @Override
    public List<Loan> findAll() {
        List<Loan> loans = new ArrayList<>();
        String sql = "SELECT * FROM loan";
        try(Connection conn = ConnectionFactory.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql)) {
            while(rs.next()){
                loans.add(getLoanFromResultSet(rs));
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
        return loans;
    }

    @Override
    public Optional<Loan> findById(int id) {
        String sql = "SELECT * FROM loan WHERE id = ?";
        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1,id);
            try(ResultSet rs = ps.executeQuery()) {
                if(rs.next()){
                    return Optional.of(getLoanFromResultSet(rs));
                }
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
        return Optional.empty();
    }

    @Override
    public boolean save(Loan loan) {
        String sql = "INSERT INTO loan (member_id, book_id, date_loaned, date_due, returned) VALUES (?, ?, ?, ?, ?)";
        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, loan.getMember().getId());
            ps.setInt(2, loan.getBook().getId());
            ps.setDate(3, loan.getDateLoaned());
            ps.setDate(4, loan.getDateDue());
            ps.setBoolean(5, loan.isReturned());
            int affectedRows = ps.executeUpdate();
            if(affectedRows == 0) return false;
            try(ResultSet genKeys = ps.getGeneratedKeys()){
                if(genKeys.next()){
                    loan.setId(genKeys.getInt(1));
                }
            }
            return true;
        }catch(SQLException e){
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean update(Loan loan) {
        String sql = "UPDATE loan SET member_id = ?, book_id = ?, date_loaned = ?, date_due = ?, returned = ? WHERE id = ?";
        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, loan.getMember().getId());
            ps.setInt(2, loan.getBook().getId());
            ps.setDate(3, loan.getDateLoaned());
            ps.setDate(4, loan.getDateDue());
            ps.setBoolean(5, loan.isReturned());
            ps.setInt(6, loan.getId());
            return ps.executeUpdate() > 0;
        }catch(SQLException e){
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM loan WHERE id = ?";
        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1,id);
            return ps.executeUpdate() > 0;
        }catch(SQLException e){
            e.printStackTrace();
            return false;
        }
    }

    private Loan getLoanFromResultSet(ResultSet rs) throws SQLException{
        Loan loan = new Loan();
        loan.setId(rs.getInt("id"));
        int memberId = rs.getInt("member_id");
        int bookId = rs.getInt("book_id");

        memberDao.findById(memberId).ifPresent(loan::setMember);
        bookDao.findById(bookId).ifPresent(loan::setBook);

        loan.setDateLoaned(rs.getDate("date_loaned"));
        loan.setDateDue(rs.getDate("date_due"));
        loan.setReturned(rs.getBoolean("returned"));
        loan.setCreatedAt(rs.getTimestamp("created_at"));
        loan.setUpdatedAt(rs.getTimestamp("updated_at"));
        return loan;
    }
}