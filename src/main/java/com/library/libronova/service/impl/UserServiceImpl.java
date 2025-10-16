/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.library.libronova.service.impl;

import com.library.libronova.dao.MemberDao;
import com.library.libronova.dao.UserDao;
import com.library.libronova.dao.impl.MemberDaoImpl;
import com.library.libronova.dao.impl.UserDaoImpl;
import com.library.libronova.exceptions.ServiceException;
import com.library.libronova.model.Member;
import com.library.libronova.model.User;
import com.library.libronova.service.UserService;
import org.apache.commons.codec.digest.DigestUtils;

import java.util.List;
import java.util.Optional;

public class UserServiceImpl implements UserService {

    private UserDao userDao = new UserDaoImpl();

    private MemberDao memberDao = new MemberDaoImpl();

    @Override
    public Optional<User> findById(int id) throws ServiceException {
        return userDao.findById(id);
    }

    @Override
    public Optional<User> findByUsername(String username) throws ServiceException {
        return userDao.findByUsername(username);
    }

    @Override
    public List<User> findAll() throws ServiceException {
        return userDao.findAll();
    }

    @Override
    public void createUser(User user) throws ServiceException {
        if (user == null) {
            throw new ServiceException("El usuario no puede ser nulo");
        }
        if (user.getUsername() == null || user.getUsername().isBlank()) {
            throw new ServiceException("El nombre de usuario es obligatorio");
        }
        if (user.getPasswordHash() == null || user.getPasswordHash().isBlank()) {
            throw new ServiceException("La contraseña es obligatoria");
        }
        // Hash password antes de guardar
        user.setPasswordHash(DigestUtils.sha256Hex(user.getPasswordHash()));
        boolean saved = userDao.save(user);
        if (!saved) {
            throw new ServiceException("Error al guardar el usuario");
        }

        if ("socio".equalsIgnoreCase(user.getRole().getName())) {
            Member member = new Member();
            member.setName(user.getUsername());
            member.setActive(true);
            boolean memberSaved = memberDao.save(member);
            if (!memberSaved) {
                throw new ServiceException("Error al crear socio asociado");
            }
        }
    }

    @Override
    public void updateUser(User user) throws ServiceException {
        if (user == null || user.getId() <= 0) {
            throw new ServiceException("Usuario inválido");
        }
        // Opcional hashear si la contraseña es modificada
        if (user.getPasswordHash() != null && !user.getPasswordHash().isBlank()) {
            user.setPasswordHash(DigestUtils.sha256Hex(user.getPasswordHash()));
        }
        boolean updated = userDao.update(user);
        if (!updated) {
            throw new ServiceException("Error al actualizar el usuario");
        }
    }

    @Override
    public void deleteUser(int id) throws ServiceException {
        if (id <= 0) {
            throw new ServiceException("ID inválido");
        }
        boolean deleted = userDao.delete(id);
        if (!deleted) {
            throw new ServiceException("Error al eliminar el usuario");
        }
    }

    @Override
    public boolean authenticate(String username, String password) throws ServiceException {
        if (username == null || password == null) {
            return false;
        }
        Optional<User> userOpt = userDao.findByUsername(username);
        if (userOpt.isEmpty()) {
            return false;
        }
        User user = userOpt.get();
        String hashedInput = DigestUtils.sha256Hex(password);
        return user.getPasswordHash().equals(hashedInput);
    }
}
