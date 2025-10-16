/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.library.libronova.dao;

import com.library.libronova.dao.impl.RoleDaoImpl;
import com.library.libronova.model.Role;
import com.library.libronova.utils.AppLogger;
import org.junit.jupiter.api.*;

import java.util.Optional;
import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.*;

public class RoleDaoTest {

    private RoleDao roleDao;
    
    private static final Logger logger = AppLogger.getLogger(RoleDaoTest.class);

    @BeforeEach
    void setup(){
        logger.info("Iniciando RoleDaoTest");
        roleDao = new RoleDaoImpl();
        logger.info("Fin de test de ejemplo");
    }

    @Test
    void testSaveAndFind() {
        logger.info("Inicio de test de ejemplo");
        Role role = new Role();
        role.setName("testrole");
        role.setDescription("Rol para prueba");

        assertTrue(roleDao.save(role));

        Optional<Role> found = roleDao.findByName("testrole");
        assertTrue(found.isPresent());
        assertEquals("testrole", found.get().getName());

        assertTrue(roleDao.delete(found.get().getId()));
        logger.info("Fin de test de ejemplo");
    }
}
