/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.library.libronova.dao;

import com.library.libronova.model.User;
import java.util.List;
import java.util.Optional;

public interface UserDao {
    Optional<User> findById(int id);
    Optional<User> findByUsername(String username);
    List<User> findAll();
    boolean save(User user);
    boolean update(User user);
    boolean delete(int id);
}