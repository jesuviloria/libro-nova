/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.library.libronova.service;

import com.google.protobuf.ServiceException;
import com.library.libronova.model.Member;
import com.library.libronova.service.impl.MemberServiceImpl;
import com.library.libronova.utils.AppLogger;
import java.util.logging.Logger;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class MemberServiceTest {

    private MemberService memberService;
    
    private static final Logger logger = AppLogger.getLogger(MemberServiceTest.class);

    @BeforeEach
    void setup() {
        logger.info("Iniciando MemberServiceTest");
        memberService = new MemberServiceImpl();
        logger.info("Fin de test de ejemplo");
    }

    @Test
    void testCreateAndFindMember() throws ServiceException, com.library.libronova.exceptions.ServiceException {
        logger.info("Inicio de test de ejemplo");
        Member member = new Member();
        member.setName("Prueba Socio");
        member.setActive(true);

        memberService.createMember(member);
        Member foundMember = memberService.findById(member.getId()).orElse(null);
        assertNotNull(foundMember);
        assertEquals("Prueba Socio", foundMember.getName());

        memberService.deleteMember(foundMember.getId());
        
        
        logger.info("Fin de test de ejemplo");
    }

}