/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.library.libronova.service;

import com.google.protobuf.ServiceException;
import com.library.libronova.model.Role;
import com.library.libronova.service.impl.RoleServiceImpl;
import com.library.libronova.utils.AppLogger;
import java.util.logging.Logger;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class RoleServiceTest {

    private RoleService roleService;
    
    private static final Logger logger = AppLogger.getLogger(RoleServiceTest.class);

    @BeforeEach
    void setup() {
        logger.info("Iniciando RoleServiceTest");
        roleService = new RoleServiceImpl();
        logger.info("Fin de test de ejemplo");
    }

    @Test
    void testCreateAndFindRole() throws ServiceException, com.library.libronova.exceptions.ServiceException {
        logger.info("Inicio de test de ejemplo");
        Role role = new Role();
        role.setName("testrole");
        role.setDescription("Rol para test");

        roleService.createRole(role);
        Role foundRole = roleService.findByName("testrole").orElse(null);
        assertNotNull(foundRole);
        assertEquals("testrole", foundRole.getName());

        roleService.deleteRole(foundRole.getId());
        logger.info("Fin de test de ejemplo");
    }
}
