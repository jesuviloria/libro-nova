/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.library.libronova.controller;

import com.library.libronova.exceptions.ServiceException;
import com.library.libronova.model.User;
import com.library.libronova.service.UserService;
import com.library.libronova.service.impl.UserServiceImpl;
import java.util.List;

public class UserController {
    private UserService userService = new UserServiceImpl();

    public List<User> getAllUsers() throws ServiceException {
        return userService.findAll();
    }

    public User getUserById(int id) throws ServiceException {
        return userService.findById(id).orElse(null);
    }

    public void addUser(User user) throws ServiceException {
        userService.createUser(user);
    }

    public void updateUser(User user) throws ServiceException {
        userService.updateUser(user);
    }

    public void deleteUser(int id) throws ServiceException {
        userService.deleteUser(id);
    }
}