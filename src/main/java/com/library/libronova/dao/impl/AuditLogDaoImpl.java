/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.library.libronova.dao.impl;


import com.library.libronova.config.ConnectionFactory;
import com.library.libronova.dao.AuditLogDao;
import com.library.libronova.model.AuditLog;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AuditLogDaoImpl implements AuditLogDao {
    
    private UserDaoImpl userDao = new UserDaoImpl();

    @Override
    public List<AuditLog> findAll() {
        List<AuditLog> logs = new ArrayList<>();
        String sql = "SELECT * FROM audit_log";
        try(Connection conn = ConnectionFactory.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql)) {
            while(rs.next()){
                logs.add(getAuditLogFromResultSet(rs));
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
        return logs;
    }

    @Override
    public boolean save(AuditLog auditLog) {
        String sql = "INSERT INTO audit_log (user_id, action) VALUES (?, ?)";
        try(Connection conn = ConnectionFactory.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1,auditLog.getUser().getId());
            ps.setString(2,auditLog.getAction());
            int affectedRows = ps.executeUpdate();
            if(affectedRows == 0) return false;
            try(ResultSet genKeys = ps.getGeneratedKeys()){
                if(genKeys.next()){
                    auditLog.setId(genKeys.getInt(1));
                }
            }
            return true;
        }catch(SQLException e){
            e.printStackTrace();
            return false;
        }
    }

    private AuditLog getAuditLogFromResultSet(ResultSet rs) throws SQLException{
        AuditLog log = new AuditLog();
        log.setId(rs.getInt("id"));
        int userId = rs.getInt("user_id");
        userDao.findById(userId).ifPresent(log::setUser);
        log.setAction(rs.getString("action"));
        log.setActionTimestamp(rs.getTimestamp("action_timestamp"));
        return log;
    }
}
