package com.university.admissions.ui;

import com.university.admissions.service.UserService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class SignUpFrame extends JFrame {
    private final JTextField usernameField = new JTextField();
    private final JPasswordField passwordField = new JPasswordField();
    private final JPasswordField confirmField = new JPasswordField();
    private final JComboBox<String> roleCombo = new JComboBox<>(new String[]{
            "VISITOR", "APPLICANT", "STUDENT", "ADVISOR", "STAFF", "COMMITTEE"
    });

    public SignUpFrame() {
        super("Create Account");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(520, 360);
        setLayout(new BorderLayout(10, 10));

        add(UITheme.header("Create your account", "Choose a role and set your credentials"), BorderLayout.NORTH);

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
        gbc.gridx = 0; gbc.gridy = r; formCard.add(UITheme.formLabel("Confirm Password:"), gbc);
        gbc.gridx = 1; gbc.gridy = r++; UITheme.styleField(confirmField); formCard.add(confirmField, gbc);
        gbc.gridx = 0; gbc.gridy = r; formCard.add(UITheme.formLabel("Role:"), gbc);
        gbc.gridx = 1; gbc.gridy = r++; formCard.add(roleCombo, gbc);

        JButton createBtn = UITheme.primaryButton("Create Account");
        JButton cancelBtn = UITheme.outlineButton("Cancel");
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        actions.setOpaque(false);
        actions.add(cancelBtn);
        actions.add(createBtn);

        JPanel center = new JPanel(new BorderLayout());
        center.setOpaque(false);
        center.setBorder(new EmptyBorder(8, 16, 16, 16));
        center.add(formCard, BorderLayout.CENTER);
        center.add(actions, BorderLayout.SOUTH);

        add(center, BorderLayout.CENTER);

        cancelBtn.addActionListener(e -> dispose());
        createBtn.addActionListener(e -> doCreate());
    }

    private void doCreate() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());
        String confirm = new String(confirmField.getPassword());
        String role = (String) roleCombo.getSelectedItem();

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Enter username and password.");
            return;
        }
        if (!password.equals(confirm)) {
            JOptionPane.showMessageDialog(this, "Passwords do not match.", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }

        boolean ok = new UserService().createUser(username, password, role);
        if (ok) {
            JOptionPane.showMessageDialog(this, "Account created. You can now log in.");
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Failed to create account (username may already exist).", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
