/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.library.libronova.view;

import com.library.libronova.controller.RoleController;
import com.library.libronova.controller.UserController;
import com.library.libronova.exceptions.ServiceException;
import com.library.libronova.model.Role;
import com.library.libronova.model.User;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class AdminView extends JFrame {

    private User user;
    private UserController userController = new UserController();
    private RoleController roleController = new RoleController();

    private JTable userTable;
    private DefaultTableModel userTableModel;

    public AdminView(User user) {
        this.user = user;
        setTitle("Panel Administrador - Usuario: " + user.getUsername());
        setSize(900, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JTabbedPane tabbedPane = new JTabbedPane();

        // Panel Usuarios
        JPanel userPanel = new JPanel(new BorderLayout());
        userTableModel = new DefaultTableModel(new String[]{"ID", "Usuario", "Rol"}, 0);
        userTable = new JTable(userTableModel);
        JScrollPane scrollPane = new JScrollPane(userTable);
        userPanel.add(scrollPane, BorderLayout.CENTER);

        JPanel userButtons = new JPanel();

        JButton btnAddUser = new JButton("Agregar Usuario");
        JButton btnEditUser = new JButton("Editar Usuario");
        JButton btnDeleteUser = new JButton("Eliminar Usuario");
        JButton btnLogout = new JButton("Logout");

        userButtons.add(btnAddUser);
        userButtons.add(btnEditUser);
        userButtons.add(btnDeleteUser);
        userButtons.add(btnLogout);

        userPanel.add(userButtons, BorderLayout.SOUTH);

        // Acción agregar usuario
        btnAddUser.addActionListener(e -> showUserForm(null));

        // Acción editar usuario
        btnEditUser.addActionListener(e -> {
            int row = userTable.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Seleccione un usuario para editar", "Atención", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int userId = (int) userTableModel.getValueAt(row, 0);
            try {
                User u = userController.getUserById(userId);
                showUserForm(u);
            } catch (ServiceException ex) {
                JOptionPane.showMessageDialog(this, "Error al cargar usuario: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // Acción eliminar usuario
        btnDeleteUser.addActionListener(e -> {
            int row = userTable.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Seleccione un usuario para eliminar", "Atención", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int userId = (int) userTableModel.getValueAt(row, 0);
            int confirm = JOptionPane.showConfirmDialog(this, "¿Eliminar usuario seleccionado?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                try {
                    userController.deleteUser(userId);
                    loadUsers();
                } catch (ServiceException ex) {
                    JOptionPane.showMessageDialog(this, "Error al eliminar usuario: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btnLogout.addActionListener(e -> {
            this.dispose(); // Cierra la ventana actual
            LoginView loginView = new LoginView();
            loginView.setVisible(true);
        });

        tabbedPane.addTab("Usuarios", userPanel);

        
        JPanel rolePanel = new JPanel(new BorderLayout());
        DefaultTableModel roleTableModel = new DefaultTableModel(new String[]{"ID", "Nombre", "Descripción"}, 0);
        JTable roleTable = new JTable(roleTableModel);
        JScrollPane roleScroll = new JScrollPane(roleTable);
        rolePanel.add(roleScroll, BorderLayout.CENTER);

        JPanel roleButtons = new JPanel();
        JButton btnAddRole = new JButton("Agregar Rol");
        JButton btnEditRole = new JButton("Editar Rol");
        JButton btnDeleteRole = new JButton("Eliminar Rol");
        roleButtons.add(btnAddRole);
        roleButtons.add(btnEditRole);
        roleButtons.add(btnDeleteRole);
        rolePanel.add(roleButtons, BorderLayout.SOUTH);

        // Cargar roles al iniciar
        try {
            List<Role> roles = roleController.getAllRoles();
            roleTableModel.setRowCount(0);
            for (Role r : roles) {
                roleTableModel.addRow(new Object[]{r.getId(), r.getName(), r.getDescription()});
            }
        } catch (ServiceException ex) {
            JOptionPane.showMessageDialog(this, "Error al cargar roles: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }

        // Acción agregar rol
        btnAddRole.addActionListener(ev -> showRoleForm(null, roleTableModel));
        // Acción editar rol
        btnEditRole.addActionListener(ev -> {
            int row = roleTable.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Seleccione un rol para editar", "Atención", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int roleId = (int) roleTableModel.getValueAt(row, 0);
            try {
                Role r = roleController.getRoleById(roleId);
                showRoleForm(r, roleTableModel);
            } catch (ServiceException ex) {
                JOptionPane.showMessageDialog(this, "Error al cargar rol: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
        // Acción eliminar rol
        btnDeleteRole.addActionListener(ev -> {
            int row = roleTable.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Seleccione un rol para eliminar", "Atención", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int roleId = (int) roleTableModel.getValueAt(row, 0);
            int confirm = JOptionPane.showConfirmDialog(this, "¿Eliminar rol seleccionado?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                try {
                    roleController.deleteRole(roleId);
                    roleTableModel.removeRow(row);
                } catch (ServiceException ex) {
                    JOptionPane.showMessageDialog(this, "Error al eliminar rol: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        tabbedPane.addTab("Roles", rolePanel);

        add(tabbedPane);

        loadUsers();
    }

    private void loadUsers() {
        try {
            List<User> users = userController.getAllUsers();
            userTableModel.setRowCount(0);
            for (User u : users) {
                userTableModel.addRow(new Object[]{u.getId(), u.getUsername(), u.getRole().getName()});
            }
        } catch (ServiceException e) {
            JOptionPane.showMessageDialog(this, "Error al cargar usuarios: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showUserForm(User userToEdit) {
        JDialog dialog = new JDialog(this, userToEdit == null ? "Agregar Usuario" : "Editar Usuario", true);
        dialog.setSize(400, 300);
        dialog.setLocationRelativeTo(this);

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));

        JTextField usernameField = new JTextField();
        JPasswordField passwordField = new JPasswordField();
        JComboBox<Role> roleCombo = new JComboBox<>();

        // Cargar roles en combo
        try {
            List<Role> roles = roleController.getAllRoles();
            DefaultComboBoxModel<Role> model = new DefaultComboBoxModel<>();
            for (Role r : roles) {
                model.addElement(r);
            }
            roleCombo.setModel(model);
        } catch (ServiceException e) {
            JOptionPane.showMessageDialog(this, "Error al cargar roles: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }

        if (userToEdit != null) {
            usernameField.setText(userToEdit.getUsername());
            roleCombo.setSelectedItem(userToEdit.getRole());
        }

        formPanel.add(new JLabel("Usuario:"));
        formPanel.add(usernameField);
        formPanel.add(new JLabel("Contraseña:"));
        formPanel.add(passwordField);
        formPanel.add(new JLabel("Rol:"));
        formPanel.add(roleCombo);

        JButton btnSave = new JButton("Guardar");
        formPanel.add(new JLabel());
        formPanel.add(btnSave);

        dialog.add(formPanel);
        btnSave.addActionListener(e -> {
            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword()).trim();
            Role selectedRole = (Role) roleCombo.getSelectedItem();

            if (username.isBlank()) {
                JOptionPane.showMessageDialog(dialog, "El usuario es obligatorio", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (userToEdit == null && password.isBlank()) {
                JOptionPane.showMessageDialog(dialog, "La contraseña es obligatoria para nuevo usuario", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (selectedRole == null) {
                JOptionPane.showMessageDialog(dialog, "Seleccione un rol", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                if (userToEdit == null) {
                    User newUser = new User();
                    newUser.setUsername(username);
                    newUser.setPasswordHash(password);
                    newUser.setRole(selectedRole);
                    userController.addUser(newUser);
                } else {
                    userToEdit.setUsername(username);
                    if (!password.isBlank()) {
                        userToEdit.setPasswordHash(password);
                    }
                    userToEdit.setRole(selectedRole);
                    userController.updateUser(userToEdit);
                }
                loadUsers();
                dialog.dispose();
            } catch (ServiceException ex) {
                JOptionPane.showMessageDialog(dialog, "Error al guardar usuario: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        dialog.setVisible(true);
    }

    private void showRoleForm(Role roleToEdit, DefaultTableModel roleTableModel) {
        JDialog dialog = new JDialog(this, roleToEdit == null ? "Agregar Rol" : "Editar Rol", true);
        dialog.setSize(400, 250);
        dialog.setLocationRelativeTo(this);

        JPanel formPanel = new JPanel(new GridLayout(3, 2, 10, 10));

        JTextField nameField = new JTextField();
        JTextArea descriptionArea = new JTextArea(3, 20);

        if (roleToEdit != null) {
            nameField.setText(roleToEdit.getName());
            descriptionArea.setText(roleToEdit.getDescription());
        }

        formPanel.add(new JLabel("Nombre:"));
        formPanel.add(nameField);
        formPanel.add(new JLabel("Descripción:"));
        formPanel.add(new JScrollPane(descriptionArea));

        JButton btnSave = new JButton("Guardar");
        formPanel.add(new JLabel());
        formPanel.add(btnSave);

        dialog.add(formPanel);
        btnSave.addActionListener(e -> {
            String name = nameField.getText().trim();
            String description = descriptionArea.getText().trim();

            if (name.isBlank()) {
                JOptionPane.showMessageDialog(dialog, "El nombre del rol es obligatorio", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            try {
                if (roleToEdit == null) {
                    Role newRole = new Role();
                    newRole.setName(name);
                    newRole.setDescription(description);
                    roleController.addRole(newRole);
                    roleTableModel.addRow(new Object[]{newRole.getId(), newRole.getName(), newRole.getDescription()});
                } else {
                    roleToEdit.setName(name);
                    roleToEdit.setDescription(description);
                    roleController.updateRole(roleToEdit);
                    // Actualizar tabla
                    int rowCount = roleTableModel.getRowCount();
                    for (int i = 0; i < rowCount; i++) {
                        if ((int) roleTableModel.getValueAt(i, 0) == roleToEdit.getId()) {
                            roleTableModel.setValueAt(name, i, 1);
                            roleTableModel.setValueAt(description, i, 2);
                            break;
                        }
                    }
                }
                dialog.dispose();
            } catch (ServiceException ex) {
                JOptionPane.showMessageDialog(dialog, "Error al guardar rol: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        dialog.setVisible(true);
    }
}
