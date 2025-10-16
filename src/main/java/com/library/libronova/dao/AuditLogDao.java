/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.library.libronova.dao;

import com.library.libronova.model.AuditLog;
import java.util.List;

public interface AuditLogDao {
    List<AuditLog> findAll();
    boolean save(AuditLog auditLog);
}
