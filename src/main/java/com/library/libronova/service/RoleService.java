/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.library.libronova.service;

import com.library.libronova.exceptions.ServiceException;
import com.library.libronova.model.Role;
import java.util.List;
import java.util.Optional;

public interface RoleService {
    List<Role> findAll() throws ServiceException;
    Optional<Role> findById(int id) throws ServiceException;
    Optional<Role> findByName(String name) throws ServiceException;
    void createRole(Role role) throws ServiceException;
    void updateRole(Role role) throws ServiceException;
    void deleteRole(int id) throws ServiceException;
}
