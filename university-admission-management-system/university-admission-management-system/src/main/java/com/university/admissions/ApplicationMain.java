package com.university.admissions;

import com.formdev.flatlaf.FlatLightLaf;
import com.university.admissions.ui.LoginFrame;
import com.university.admissions.ui.UITheme;

import javax.swing.*;

public class ApplicationMain {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                FlatLightLaf.setup();
            } catch (Exception ignored) {}

            UITheme.init();

            LoginFrame frame = new LoginFrame();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
