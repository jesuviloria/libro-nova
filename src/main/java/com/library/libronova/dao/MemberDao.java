/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.library.libronova.dao;

import com.library.libronova.model.Member;
import java.util.List;
import java.util.Optional;

public interface MemberDao {
    List<Member> findAll();
    Optional<Member> findById(int id);
    boolean save(Member member);
    boolean update(Member member);
    boolean delete(int id);

    public Optional<Member> findByName(String miembro_prueba_DAO);
}
