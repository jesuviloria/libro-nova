/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.library.libronova.service;

import com.library.libronova.exceptions.ServiceException;
import com.library.libronova.model.Member;
import java.util.List;
import java.util.Optional;

public interface MemberService {
    List<Member> findAll() throws ServiceException;
    Optional<Member> findById(int id) throws ServiceException;
    void createMember(Member member) throws ServiceException;
    void updateMember(Member member) throws ServiceException;
    void deleteMember(int id) throws ServiceException;
}
