/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.library.libronova.model;

import java.sql.Timestamp;

public class AuditLog {
    private int id;
    private User user;
    private String action;
    private Timestamp actionTimestamp;

    public AuditLog() {}

    public AuditLog(int id, User user, String action, Timestamp actionTimestamp) {
        this.id = id;
        this.user = user;
        this.action = action;
        this.actionTimestamp = actionTimestamp;
    }

    // Getters y setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }
    public Timestamp getActionTimestamp() { return actionTimestamp; }
    public void setActionTimestamp(Timestamp actionTimestamp) { this.actionTimestamp = actionTimestamp; }

    @Override
    public String toString() {
        return this.action;
    }
}
