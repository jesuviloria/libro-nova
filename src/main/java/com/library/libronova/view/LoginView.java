/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.library.libronova.view;

import com.library.libronova.controller.LoginController;
import com.library.libronova.exceptions.ServiceException;
import com.library.libronova.model.User;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class LoginView extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private LoginController loginController = new LoginController();

    public LoginView() {
        setTitle("Login Biblioteca");
        setSize(350, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        add(panel);

        panel.add(new JLabel("Usuario:"));
        usernameField = new JTextField();
        panel.add(usernameField);

        panel.add(new JLabel("Contraseña:"));
        passwordField = new JPasswordField();
        panel.add(passwordField);

        loginButton = new JButton("Ingresar");
        panel.add(new JLabel());
        panel.add(loginButton);

        loginButton.addActionListener(this::performLogin);
    }

    private void performLogin(ActionEvent e) {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        try {
            User user = loginController.authenticate(username, password);
            if (user == null) {
                JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Abrir ventana según rol
            String role = user.getRole().getName();
            switch (role.toLowerCase()) {
                case "administrador":
                    new AdminView(user).setVisible(true);
                    break;
                case "bibliotecario":
                    new LibrarianView(user).setVisible(true);
                    break;
                case "socio":
                    new MemberView(user).setVisible(true);
                    break;
                default:
                    JOptionPane.showMessageDialog(this, "Rol no definido para el usuario", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
            }
            this.dispose();
        } catch (ServiceException ex) {
            JOptionPane.showMessageDialog(this, "Error al autenticar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
