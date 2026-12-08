package com.university.admissions.ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class MainDashboard extends JFrame {
    private final String role;

    public MainDashboard(String role) {
        super("Admissions Dashboard - " + role);
        this.role = role;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 640);
        setLayout(new BorderLayout());

        add(UITheme.header("Admissions Dashboard", "Signed in as: " + role), BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(2, 3, 12, 12));
        grid.setOpaque(false);

        JButton visitorBtn = UITheme.outlineButton("Visitor Module");
        JButton applicantBtn = UITheme.outlineButton("Applicant Module");
        JButton studentBtn = UITheme.outlineButton("Student Module");
        JButton advisorBtn = UITheme.outlineButton("Advisor Module");
        JButton staffBtn = UITheme.outlineButton("Admission Staff Module");
        JButton committeeBtn = UITheme.outlineButton("Faculty Committee Module");

        for (JButton b : new JButton[]{visitorBtn, applicantBtn, studentBtn, advisorBtn, staffBtn, committeeBtn}) {
            b.setHorizontalAlignment(SwingConstants.CENTER);
            b.setPreferredSize(new Dimension(220, 120));
        }

        grid.add(visitorBtn);
        grid.add(applicantBtn);
        grid.add(studentBtn);
        grid.add(advisorBtn);
        grid.add(staffBtn);
        grid.add(committeeBtn);

        JPanel center = new JPanel(new BorderLayout());
        center.setOpaque(false);
        center.setBorder(new EmptyBorder(16, 16, 16, 16));
        center.add(grid, BorderLayout.CENTER);

        add(center, BorderLayout.CENTER);

        visitorBtn.addActionListener(e -> new VisitorFrame().setVisible(true));
        applicantBtn.addActionListener(e -> new ApplicantFrame().setVisible(true));
        studentBtn.addActionListener(e -> new StudentFrame().setVisible(true));
        advisorBtn.addActionListener(e -> new AdvisorFrame().setVisible(true));
        staffBtn.addActionListener(e -> new AdmissionStaffFrame().setVisible(true));
        committeeBtn.addActionListener(e -> new FacultyCommitteeFrame().setVisible(true));
    }
}
