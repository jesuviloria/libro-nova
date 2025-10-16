/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.library.libronova.controller;

import com.library.libronova.exceptions.ServiceException;
import com.library.libronova.model.Member;
import com.library.libronova.service.MemberService;
import com.library.libronova.service.impl.MemberServiceImpl;
import java.util.List;

public class MemberController {
    private MemberService memberService = new MemberServiceImpl();

    public List<Member> getAllMembers() throws ServiceException {
        return memberService.findAll();
    }

    public Member getMemberById(int id) throws ServiceException {
        return memberService.findById(id).orElse(null);
    }

    public void addMember(Member member) throws ServiceException {
        memberService.createMember(member);
    }

    public void updateMember(Member member) throws ServiceException {
        memberService.updateMember(member);
    }

    public void deleteMember(int id) throws ServiceException {
        memberService.deleteMember(id);
    }
}
