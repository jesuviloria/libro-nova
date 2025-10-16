/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.library.libronova.service.impl;

import com.library.libronova.dao.AuditLogDao;
import com.library.libronova.dao.impl.AuditLogDaoImpl;
import com.library.libronova.exceptions.ServiceException;
import com.library.libronova.model.AuditLog;
import com.library.libronova.service.AuditLogService;
import java.util.List;

public class AuditLogServiceImpl implements AuditLogService {

    private AuditLogDao auditLogDao = new AuditLogDaoImpl();

    @Override
    public List<AuditLog> findAll() throws ServiceException {
        return auditLogDao.findAll();
    }

    @Override
    public void addLog(AuditLog log) throws ServiceException {
        if (log == null) throw new ServiceException("Registro de auditoría no puede ser nulo");
        boolean saved = auditLogDao.save(log);
        if (!saved) throw new ServiceException("Error al guardar registro de auditoría");
    }
}