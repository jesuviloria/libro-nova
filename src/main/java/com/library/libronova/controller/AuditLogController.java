/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.library.libronova.controller;

import com.library.libronova.exceptions.ServiceException;
import com.library.libronova.model.AuditLog;
import com.library.libronova.service.AuditLogService;
import com.library.libronova.service.impl.AuditLogServiceImpl;
import java.util.List;

public class AuditLogController {
    private AuditLogService auditLogService = new AuditLogServiceImpl();

    public List<AuditLog> getAllLogs() throws ServiceException {
        return auditLogService.findAll();
    }

    public void addLog(AuditLog log) throws ServiceException {
        auditLogService.addLog(log);
    }
}