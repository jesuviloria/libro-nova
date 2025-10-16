/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.library.libronova.service;

import com.library.libronova.exceptions.ServiceException;
import com.library.libronova.model.AuditLog;
import java.util.List;

public interface AuditLogService {
    List<AuditLog> findAll() throws ServiceException;
    void addLog(AuditLog log) throws ServiceException;
}
