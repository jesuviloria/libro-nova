/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.library.libronova.dao;

import com.library.libronova.model.Role;
import java.util.List;
import java.util.Optional;

public interface RoleDao {
    List<Role> findAll();
    Optional<Role> findById(int id);
    Optional<Role> findByName(String name);
    boolean save(Role role);
    boolean update(Role role);
    boolean delete(int id);
}
