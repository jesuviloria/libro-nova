/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.library.libronova.service;

import com.google.protobuf.ServiceException;
import com.library.libronova.model.Role;
import com.library.libronova.model.User;
import com.library.libronova.service.impl.RoleServiceImpl;
import com.library.libronova.service.impl.UserServiceImpl;
import com.library.libronova.utils.AppLogger;

import java.util.logging.Logger;

import org.junit.jupiter.api.*;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class UserServiceTest {
    
    
    private static final Logger logger = AppLogger.getLogger(UserServiceTest.class);

    private UserService userService;
    private RoleService roleService;
    private Role socioRole;

    @BeforeEach
    void setup() throws ServiceException, com.library.libronova.exceptions.ServiceException {
        
        logger.info("Iniciando UserServiceTest");
        userService = new UserServiceImpl();
        roleService = new RoleServiceImpl();

        Optional<Role> optRole = roleService.findByName("socio");
        if (optRole.isPresent()) {
            socioRole = optRole.get();
        } else {
            Role newRole = new Role();
            newRole.setName("socio");
            newRole.setDescription("Rol socio creado para pruebas");
            roleService.createRole(newRole);
            socioRole = newRole;
        }
        logger.info("Fin de test de ejemplo");
    }

    @Test
    void testCreateAndFindUser() throws ServiceException, com.library.libronova.exceptions.ServiceException {
        logger.info("Inicio de test de ejemplo");
        User user = new User();
        user.setUsername("testuser");
        user.setPasswordHash("testpass");
        user.setRole(socioRole);

        userService.createUser(user);

        User foundUser = userService.findByUsername("testuser").orElse(null);
        assertNotNull(foundUser);
        assertEquals("testuser", foundUser.getUsername());

        userService.deleteUser(foundUser.getId());
        logger.info("Fin de test de ejemplo");
    }

    @Test
    void testAuthenticate() throws ServiceException, com.library.libronova.exceptions.ServiceException {
        logger.info("Inicio de test de ejemplo");
        User user = new User();
        user.setUsername("authuser");
        user.setPasswordHash("authpass");
        user.setRole(socioRole);

        userService.createUser(user);

        assertTrue(userService.authenticate("authuser", "authpass"));
        assertFalse(userService.authenticate("authuser", "wrongpass"));

        User foundUser = userService.findByUsername("authuser").orElse(null);
        if (foundUser != null) userService.deleteUser(foundUser.getId());
        logger.info("Fin de test de ejemplo");
    }
}