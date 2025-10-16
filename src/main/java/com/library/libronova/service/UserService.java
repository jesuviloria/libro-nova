/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.library.libronova.service;


import com.library.libronova.exceptions.ServiceException;
import com.library.libronova.model.User;
import java.util.Optional;
import java.util.List;

public interface UserService {
    Optional<User> findById(int id) throws ServiceException;
    Optional<User> findByUsername(String username) throws ServiceException;
    List<User> findAll() throws ServiceException;
    void createUser(User user) throws ServiceException;
    void updateUser(User user) throws ServiceException;
    void deleteUser(int id) throws ServiceException;
    boolean authenticate(String username, String password) throws ServiceException; 
}
