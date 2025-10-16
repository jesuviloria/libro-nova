/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.library.libronova.service.impl;

import com.library.libronova.dao.RoleDao;
import com.library.libronova.dao.impl.RoleDaoImpl;
import com.library.libronova.exceptions.ServiceException;
import com.library.libronova.model.Role;
import com.library.libronova.service.RoleService;
import java.util.List;
import java.util.Optional;

public class RoleServiceImpl implements RoleService {

    private RoleDao roleDao = new RoleDaoImpl();

    @Override
    public List<Role> findAll() throws ServiceException {
        return roleDao.findAll();
    }

    @Override
    public Optional<Role> findById(int id) throws ServiceException {
        return roleDao.findById(id);
    }

    @Override
    public Optional<Role> findByName(String name) throws ServiceException {
        if (name == null || name.isBlank()) {
            throw new ServiceException("El nombre del rol no puede estar vacío");
        }
        return roleDao.findByName(name);
    }

    @Override
    public void createRole(Role role) throws ServiceException {
        if (role == null) throw new ServiceException("El rol no puede ser nulo");
        if (role.getName() == null || role.getName().isBlank()) {
            throw new ServiceException("El nombre del rol es obligatorio");
        }
        // Verificar que no exista un rol con el mismo nombre
        Optional<Role> existing = roleDao.findByName(role.getName());
        if (existing.isPresent()) {
            throw new ServiceException("Ya existe un rol con ese nombre");
        }
        boolean saved = roleDao.save(role);
        if (!saved) {
            throw new ServiceException("Error al guardar el rol");
        }
    }

    @Override
    public void updateRole(Role role) throws ServiceException {
        if (role == null || role.getId() <= 0) throw new ServiceException("Rol inválido");
        boolean updated = roleDao.update(role);
        if (!updated) throw new ServiceException("Error al actualizar el rol");
    }

    @Override
    public void deleteRole(int id) throws ServiceException {
        if (id <= 0) throw new ServiceException("ID inválido");
        boolean deleted = roleDao.delete(id);
        if (!deleted) throw new ServiceException("Error al eliminar el rol");
    }
}