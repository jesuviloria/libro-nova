/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.library.libronova.service.impl;

import com.library.libronova.dao.MemberDao;
import com.library.libronova.dao.impl.MemberDaoImpl;
import com.library.libronova.exceptions.ServiceException;
import com.library.libronova.model.Member;
import com.library.libronova.service.MemberService;
import java.util.List;
import java.util.Optional;

public class MemberServiceImpl implements MemberService {

    private MemberDao memberDao = new MemberDaoImpl();

    @Override
    public List<Member> findAll() throws ServiceException {
        return memberDao.findAll();
    }

    @Override
    public Optional<Member> findById(int id) throws ServiceException {
        return memberDao.findById(id);
    }

    @Override
    public void createMember(Member member) throws ServiceException {
        if (member == null) throw new ServiceException("Socio no puede ser nulo");
        if (member.getName() == null || member.getName().isBlank()) {
            throw new ServiceException("Nombre es obligatorio");
        }
        boolean saved = memberDao.save(member);
        if (!saved) throw new ServiceException("Error al guardar el socio");
    }

    @Override
    public void updateMember(Member member) throws ServiceException {
        if (member == null || member.getId() <= 0) throw new ServiceException("Socio inválido");
        boolean updated = memberDao.update(member);
        if (!updated) throw new ServiceException("Error al actualizar el socio");
    }

    @Override
    public void deleteMember(int id) throws ServiceException {
        if (id <= 0) throw new ServiceException("ID inválido");
        boolean deleted = memberDao.delete(id);
        if (!deleted) throw new ServiceException("Error al eliminar el socio");
    }
}
