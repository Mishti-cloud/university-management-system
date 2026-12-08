package com.university.admissions.ui;

import com.university.admissions.service.CommitteeService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public class FacultyCommitteeFrame extends JFrame {
    private final CommitteeService service = new CommitteeService();

    public FacultyCommitteeFrame() {
        super("Faculty Committee Module");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(900, 560);
        setLayout(new BorderLayout());

        add(UITheme.header("Faculty Committee", "Schedule applicant interviews"), BorderLayout.NORTH);

        JPanel top = UITheme.surfacePanel(new GridLayout(0, 2, 8, 8));
        JTextField applicantId = new JTextField();
        JTextField committeeName = new JTextField("Default Committee");
        UITheme.styleField(applicantId);
        UITheme.styleField(committeeName);
        top.add(UITheme.formLabel("Applicant ID:")); top.add(applicantId);
        top.add(UITheme.formLabel("Committee Name:")); top.add(committeeName);
        JButton schedule = UITheme.primaryButton("Schedule Interview (Now)");

        JTable interviews = new JTable();

        JPanel center = new JPanel(new BorderLayout());
        center.setOpaque(false);
        center.setBorder(new EmptyBorder(8, 16, 16, 16));
        center.add(top, BorderLayout.NORTH);
        center.add(new JScrollPane(interviews), BorderLayout.CENTER);
        center.add(schedule, BorderLayout.SOUTH);
        add(center, BorderLayout.CENTER);

        schedule.addActionListener(e -> {
            try {
                int appId = Integer.parseInt(applicantId.getText().trim());
                boolean ok = service.scheduleInterview(appId, committeeName.getText(), Timestamp.valueOf(LocalDateTime.now()));
                JOptionPane.showMessageDialog(this, ok ? "Scheduled" : "Failed to schedule");
                refresh(interviews);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Enter a valid Applicant ID");
            }
        });

        refresh(interviews);
    }

    private void refresh(JTable table) {
        List<Map<String, Object>> rows = service.listInterviews();
        String[] cols = {"ID", "Applicant ID", "Committee", "Scheduled At", "Result"};
        Object[][] data = new Object[rows.size()][cols.length];
        for (int i = 0; i < rows.size(); i++) {
            Map<String, Object> r = rows.get(i);
            data[i][0] = r.get("id");
            data[i][1] = r.get("applicant_id");
            data[i][2] = r.get("committee");
            data[i][3] = r.get("scheduled_at");
            data[i][4] = r.get("result");
        }
        table.setModel(new javax.swing.table.DefaultTableModel(data, cols));
    }
}
