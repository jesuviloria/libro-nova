/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.library.libronova.controller;


import com.library.libronova.exceptions.ServiceException;
import com.library.libronova.model.Role;
import com.library.libronova.service.RoleService;
import com.library.libronova.service.impl.RoleServiceImpl;
import java.util.List;

public class RoleController {
    private RoleService roleService = new RoleServiceImpl();

    public List<Role> getAllRoles() throws ServiceException {
        return roleService.findAll();
    }

    public Role getRoleById(int id) throws ServiceException {
        return roleService.findById(id).orElse(null);
    }

    public void addRole(Role role) throws ServiceException {
        roleService.createRole(role);
    }

    public void updateRole(Role role) throws ServiceException {
        roleService.updateRole(role);
    }

    public void deleteRole(int id) throws ServiceException {
        roleService.deleteRole(id);
    }
}