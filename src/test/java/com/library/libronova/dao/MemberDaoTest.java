/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.library.libronova.dao;

import com.library.libronova.dao.impl.MemberDaoImpl;
import com.library.libronova.model.Member;
import com.library.libronova.utils.AppLogger;
import org.junit.jupiter.api.*;

import java.util.Optional;
import java.util.logging.Logger;

import static org.junit.jupiter.api.Assertions.*;

public class MemberDaoTest {

    private MemberDao memberDao;
    
    private static final Logger logger = AppLogger.getLogger(MemberDaoTest.class);

    @BeforeEach
    void setup(){
        logger.info("Iniciando MemberDaoTest");
        memberDao = new MemberDaoImpl();
        logger.info("Fin de test de ejemplo");
    }

    @Test
    void testSaveAndFind() {
        logger.info("Inicio de test de ejemplo");
        Member member = new Member();
        member.setName("Miembro prueba DAO");
        member.setActive(true);

        assertTrue(memberDao.save(member));

        Optional<Member> found = memberDao.findByName("Miembro prueba DAO");
        assertTrue(found.isPresent());
        assertEquals("Miembro prueba DAO", found.get().getName());

        assertTrue(memberDao.delete(found.get().getId()));
        logger.info("Fin de test de ejemplo");
    }
}