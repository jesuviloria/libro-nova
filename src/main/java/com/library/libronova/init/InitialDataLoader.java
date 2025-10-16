/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.library.libronova.init;

import com.library.libronova.dao.RoleDao;
import com.library.libronova.dao.UserDao;
import com.library.libronova.dao.impl.RoleDaoImpl;
import com.library.libronova.dao.impl.UserDaoImpl;
import com.library.libronova.model.Role;
import com.library.libronova.model.User;
import org.apache.commons.codec.digest.DigestUtils;

public class InitialDataLoader {
    public static void main(String[] args) {
        try {
            RoleDao roleDao = new RoleDaoImpl();
            UserDao userDao = new UserDaoImpl();

            // Crear rol administrador si no existe
            Role adminRole = roleDao.findByName("administrador").orElse(null);
            if (adminRole == null) {
                adminRole = new Role();
                adminRole.setName("administrador");
                adminRole.setDescription("Rol con todos los privilegios");
                roleDao.save(adminRole);
                System.out.println("Rol administrador creado");
            }

            // Crear rol bibliotecario si no existe
            Role librarianRole = roleDao.findByName("bibliotecario").orElse(null);
            if (librarianRole == null) {
                librarianRole = new Role();
                librarianRole.setName("bibliotecario");
                librarianRole.setDescription("Rol con permisos para gestión de biblioteca");
                roleDao.save(librarianRole);
                System.out.println("Rol bibliotecario creado");
            }

            // Crear rol socio si no existe
            Role memberRole = roleDao.findByName("socio").orElse(null);
            if (memberRole == null) {
                memberRole = new Role();
                memberRole.setName("socio");
                memberRole.setDescription("Rol con permisos para usuario socio");
                roleDao.save(memberRole);
                System.out.println("Rol socio creado");
            }

            // Crear usuario admin si no existe
            if (userDao.findByUsername("admin").isEmpty()) {
                User adminUser = new User();
                adminUser.setUsername("admin");
                adminUser.setPasswordHash(DigestUtils.sha256Hex("admin123"));
                adminUser.setRole(adminRole);
                if (userDao.save(adminUser)) {
                    System.out.println("Usuario administrador creado");
                }
            }

            // Crear usuario bibliotecario si no existe
            if (userDao.findByUsername("librarian").isEmpty()) {
                User librarianUser = new User();
                librarianUser.setUsername("librarian");
                librarianUser.setPasswordHash(DigestUtils.sha256Hex("lib123"));
                librarianUser.setRole(librarianRole);
                if (userDao.save(librarianUser)) {
                    System.out.println("Usuario bibliotecario creado");
                }
            }

            // Crear usuario socio si no existe
            if (userDao.findByUsername("member").isEmpty()) {
                User memberUser = new User();
                memberUser.setUsername("member");
                memberUser.setPasswordHash(DigestUtils.sha256Hex("mem123"));
                memberUser.setRole(memberRole);
                if (userDao.save(memberUser)) {
                    System.out.println("Usuario socio creado");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
