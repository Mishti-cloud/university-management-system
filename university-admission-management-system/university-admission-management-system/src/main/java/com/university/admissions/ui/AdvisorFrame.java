package com.university.admissions.ui;

import com.university.admissions.service.AdvisorService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class AdvisorFrame extends JFrame {
    private final AdvisorService service = new AdvisorService();

    public AdvisorFrame() {
        super("Advisor Module");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(900, 560);
        setLayout(new BorderLayout());

        add(UITheme.header("Advisor", "Record academic advice for students"), BorderLayout.NORTH);

        JPanel form = UITheme.surfacePanel(new GridLayout(0, 2, 8, 8));
        JTextField studentNo = new JTextField();
        JTextArea note = new JTextArea(5, 20);
        UITheme.styleField(studentNo);
        note.setBorder(new javax.swing.border.CompoundBorder(new javax.swing.border.LineBorder(new Color(0xD1D5DB)), new EmptyBorder(6,8,6,8)));
        form.add(UITheme.formLabel("Student No:")); form.add(studentNo);
        form.add(UITheme.formLabel("Advice Note:")); form.add(new JScrollPane(note));

        JButton save = UITheme.primaryButton("Save Advice");

        JPanel center = new JPanel(new BorderLayout());
        center.setOpaque(false);
        center.setBorder(new EmptyBorder(8, 16, 16, 16));
        center.add(form, BorderLayout.NORTH);
        center.add(save, BorderLayout.SOUTH);
        add(center, BorderLayout.CENTER);

        save.addActionListener(e -> {
            boolean ok = service.saveAdvice(studentNo.getText().trim(), note.getText().trim());
            JOptionPane.showMessageDialog(this, ok ? "Saved" : "Failed to save");
            if (ok) { studentNo.setText(""); note.setText(""); }
        });
    }
}
