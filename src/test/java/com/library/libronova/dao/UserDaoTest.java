/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.library.libronova.dao;

import com.library.libronova.dao.impl.RoleDaoImpl;
import com.library.libronova.dao.impl.UserDaoImpl;
import com.library.libronova.model.Role;
import com.library.libronova.model.User;
import com.library.libronova.utils.AppLogger;
import org.junit.jupiter.api.*;

import java.util.Optional;
import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.*;

public class UserDaoTest {

    private UserDao userDao;
    private RoleDao roleDao;
    private Role socioRole;
    
    private static final Logger logger = AppLogger.getLogger(UserDaoTest.class);

    @BeforeEach
    void setUp() {
        logger.info("Iniciando UserDaoTest");
        userDao = new UserDaoImpl();
        roleDao = new RoleDaoImpl();

        Optional<Role> optRole = roleDao.findByName("socio");
        if (optRole.isPresent()) {
            socioRole = optRole.get();
        } else {
            Role newRole = new Role();
            newRole.setName("socio");
            newRole.setDescription("Rol de socio para pruebas");
            roleDao.save(newRole);
            socioRole = roleDao.findByName("socio").orElseThrow();
        }
        logger.info("Fin de test de ejemplo");
    }

    @Test
    void testSaveAndFind() {
        logger.info("Inicio de test de ejemplo");
        User user = new User();
        user.setUsername("daoTestUser");
        user.setPasswordHash("pass");
        user.setRole(socioRole);

        assertTrue(userDao.save(user));

        Optional<User> found = userDao.findByUsername("daoTestUser");
        assertTrue(found.isPresent());
        assertEquals("daoTestUser", found.get().getUsername());

        assertTrue(userDao.delete(found.get().getId()));
        logger.info("Fin de test de ejemplo");
    }
}

