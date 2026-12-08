package com.university.admissions.ui;

import com.university.admissions.db.DB;
import com.university.admissions.service.AuthService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class LoginFrame extends JFrame {
    private final JTextField usernameField = new JTextField();
    private final JPasswordField passwordField = new JPasswordField();
    private final JComboBox<String> roleCombo = new JComboBox<>(new String[]{
            "VISITOR", "APPLICANT", "STUDENT", "ADVISOR", "STAFF", "COMMITTEE"
    });

    public LoginFrame() {
        super("University Admissions - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(520, 360);
        setLayout(new BorderLayout(10, 10));

        add(UITheme.header("Welcome", "Log in to continue"), BorderLayout.NORTH);

        JPanel formCard = UITheme.surfacePanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        int r = 0;
        gbc.gridx = 0; gbc.gridy = r; formCard.add(UITheme.formLabel("Username:"), gbc);
        gbc.gridx = 1; gbc.gridy = r++; UITheme.styleField(usernameField); formCard.add(usernameField, gbc);
        gbc.gridx = 0; gbc.gridy = r; formCard.add(UITheme.formLabel("Password:"), gbc);
        gbc.gridx = 1; gbc.gridy = r++; UITheme.styleField(passwordField); formCard.add(passwordField, gbc);
        gbc.gridx = 0; gbc.gridy = r; formCard.add(UITheme.formLabel("Role:"), gbc);
        gbc.gridx = 1; gbc.gridy = r++; formCard.add(roleCombo, gbc);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton loginBtn = UITheme.primaryButton("Login");
        JButton testDbBtn = UITheme.outlineButton("Test DB");
        JButton signUpBtn = UITheme.outlineButton("Sign Up");
        actions.setOpaque(false);
        actions.add(signUpBtn);
        actions.add(testDbBtn);
        actions.add(loginBtn);

        JPanel center = new JPanel(new BorderLayout());
        center.setOpaque(false);
        center.setBorder(new EmptyBorder(8, 16, 16, 16));
        center.add(formCard, BorderLayout.CENTER);
        center.add(actions, BorderLayout.SOUTH);

        add(center, BorderLayout.CENTER);

        loginBtn.addActionListener(e -> doLogin());
        testDbBtn.addActionListener(e -> {
            boolean ok = DB.testConnection();
            JOptionPane.showMessageDialog(this,
                    ok ? "Database connection OK" : "Database connection FAILED",
                    "DB Connectivity",
                    ok ? JOptionPane.INFORMATION_MESSAGE : JOptionPane.ERROR_MESSAGE);
        });
        signUpBtn.addActionListener(e -> {
            SignUpFrame su = new SignUpFrame();
            su.setLocationRelativeTo(this);
            su.setVisible(true);
        });
    }

    private void doLogin() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        String role = (String) roleCombo.getSelectedItem();

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter username and password.");
            return;
        }

        boolean ok = new AuthService().authenticate(username, password, role);
        if (ok) {
            SwingUtilities.invokeLater(() -> {
                MainDashboard dash = new MainDashboard(role);
                dash.setLocationRelativeTo(null);
                dash.setVisible(true);
            });
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid credentials or role.", "Login Failed", JOptionPane.ERROR_MESSAGE);
        }
    }
}
