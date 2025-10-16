/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.library.libronova.model;

import java.sql.Date;
import java.sql.Timestamp;

public class Loan {
    private int id;
    private Member member;
    private Book book;
    private Date dateLoaned;
    private Date dateDue;
    private boolean returned;
    private Timestamp createdAt;
    private Timestamp updatedAt;

    public Loan() {}

    public Loan(int id, Member member, Book book, Date dateLoaned, Date dateDue, boolean returned, Timestamp createdAt, Timestamp updatedAt) {
        this.id = id;
        this.member = member;
        this.book = book;
        this.dateLoaned = dateLoaned;
        this.dateDue = dateDue;
        this.returned = returned;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // Getters y setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public Member getMember() { return member; }
    public void setMember(Member member) { this.member = member; }
    public Book getBook() { return book; }
    public void setBook(Book book) { this.book = book; }
    public Date getDateLoaned() { return dateLoaned; }
    public void setDateLoaned(Date dateLoaned) { this.dateLoaned = dateLoaned; }
    public Date getDateDue() { return dateDue; }
    public void setDateDue(Date dateDue) { this.dateDue = dateDue; }
    public boolean isReturned() { return returned; }
    public void setReturned(boolean returned) { this.returned = returned; }
    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }
    public Timestamp getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Timestamp updatedAt) { this.updatedAt = updatedAt; }

    @Override
    public String toString() {
        return "Loan{id=" + id + ", member=" + member.getName() + ", book=" + book.getTitle() + ", returned=" + returned + '}';
    }
}