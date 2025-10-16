/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.library.libronova.controller;

import com.library.libronova.exceptions.ServiceException;
import com.library.libronova.model.User;
import com.library.libronova.service.UserService;
import com.library.libronova.service.impl.UserServiceImpl;
import java.util.Optional;

public class LoginController {
    private UserService userService = new UserServiceImpl();

    /**
     * Método para autenticar usuarios con username y password.
     * Retorna el usuario con su rol si la autenticación es exitosa
     * o null si es fallida.
     */
    public User authenticate(String username, String password) throws ServiceException {
        boolean valid = userService.authenticate(username, password);
        if (!valid) return null;
        Optional<User> userOpt = userService.findByUsername(username);
        return userOpt.orElse(null);
    }
}
