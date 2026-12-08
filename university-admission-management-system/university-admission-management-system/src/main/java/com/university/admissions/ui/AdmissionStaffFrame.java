package com.university.admissions.ui;

import com.university.admissions.service.StaffService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;
import java.util.Map;

public class AdmissionStaffFrame extends JFrame {
    private final StaffService service = new StaffService();

    public AdmissionStaffFrame() {
        super("Admission Staff Module");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(960, 600);
        setLayout(new BorderLayout());

        add(UITheme.header("Admission Staff", "Manage staff and review data"), BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();

        // Staff tab (add staff)
        JPanel staffTab = new JPanel(new BorderLayout());
        JPanel staffForm = UITheme.surfacePanel(new GridLayout(0, 2, 8, 8));
        JTextField staffName = new JTextField();
        JTextField staffEmail = new JTextField();
        UITheme.styleField(staffName); UITheme.styleField(staffEmail);
        staffForm.add(UITheme.formLabel("Name:")); staffForm.add(staffName);
        staffForm.add(UITheme.formLabel("Email:")); staffForm.add(staffEmail);
        JButton addStaffBtn = UITheme.primaryButton("Add Staff");
        JTable staffTable = new JTable();
        JPanel staffCenter = new JPanel(new BorderLayout());
        staffCenter.setOpaque(false);
        staffCenter.setBorder(new EmptyBorder(8, 16, 16, 16));
        staffCenter.add(staffForm, BorderLayout.NORTH);
        staffCenter.add(new JScrollPane(staffTable), BorderLayout.CENTER);
        staffCenter.add(addStaffBtn, BorderLayout.SOUTH);
        staffTab.add(staffCenter, BorderLayout.CENTER);

        // Visitors tab
        JPanel visitors = new JPanel(new BorderLayout());
        JTable visitorsTable = new JTable();
        JButton refreshVisitors = UITheme.outlineButton("Refresh Visitors");
        JPanel visitorsCenter = new JPanel(new BorderLayout());
        visitorsCenter.setOpaque(false);
        visitorsCenter.setBorder(new EmptyBorder(8,16,16,16));
        visitorsCenter.add(new JScrollPane(visitorsTable), BorderLayout.CENTER);
        visitorsCenter.add(refreshVisitors, BorderLayout.SOUTH);
        visitors.add(visitorsCenter, BorderLayout.CENTER);

        // Applicants tab
        JPanel applicants = new JPanel(new BorderLayout());
        JTable applicantsTable = new JTable();
        JButton refreshApplicants = UITheme.outlineButton("Refresh Applicants");
        JPanel applicantsCenter = new JPanel(new BorderLayout());
        applicantsCenter.setOpaque(false);
        applicantsCenter.setBorder(new EmptyBorder(8,16,16,16));
        applicantsCenter.add(new JScrollPane(applicantsTable), BorderLayout.CENTER);
        applicantsCenter.add(refreshApplicants, BorderLayout.SOUTH);
        applicants.add(applicantsCenter, BorderLayout.CENTER);

        tabs.add("Staff", staffTab);
        tabs.add("Visitors", visitors);
        tabs.add("Applicants", applicants);

        add(tabs, BorderLayout.CENTER);

        addStaffBtn.addActionListener(e -> {
            boolean ok = service.addStaff(staffName.getText(), staffEmail.getText());
            JOptionPane.showMessageDialog(this, ok ? "Staff added" : "Failed to add staff");
            if (ok) { staffName.setText(""); staffEmail.setText(""); }
            refreshStaff(staffTable);
        });
        refreshVisitors.addActionListener(e -> refreshVisitors(visitorsTable));
        refreshApplicants.addActionListener(e -> refreshApplicants(applicantsTable));

        // initial loads
        refreshStaff(staffTable);
        refreshVisitors(visitorsTable);
        refreshApplicants(applicantsTable);
    }

    private void refreshStaff(JTable table) {
        List<Map<String, Object>> rows = service.listStaff();
        String[] cols = {"ID", "Name", "Email"};
        Object[][] data = new Object[rows.size()][cols.length];
        for (int i = 0; i < rows.size(); i++) {
            Map<String, Object> r = rows.get(i);
            data[i][0] = r.get("id");
            data[i][1] = r.get("name");
            data[i][2] = r.get("email");
        }
        table.setModel(new javax.swing.table.DefaultTableModel(data, cols));
    }

    private void refreshVisitors(JTable table) {
        List<Map<String, Object>> rows = service.listVisitors();
        String[] cols = {"ID", "Name", "Email", "Phone"};
        Object[][] data = new Object[rows.size()][cols.length];
        for (int i = 0; i < rows.size(); i++) {
            Map<String, Object> r = rows.get(i);
            data[i][0] = r.get("id");
            data[i][1] = r.get("name");
            data[i][2] = r.get("email");
            data[i][3] = r.get("phone");
        }
        table.setModel(new javax.swing.table.DefaultTableModel(data, cols));
    }

    private void refreshApplicants(JTable table) {
        List<Map<String, Object>> rows = service.listApplicants();
        String[] cols = {"ID", "Name", "Email", "Status", "Fee Paid"};
        Object[][] data = new Object[rows.size()][cols.length];
        for (int i = 0; i < rows.size(); i++) {
            Map<String, Object> r = rows.get(i);
            data[i][0] = r.get("id");
            data[i][1] = r.get("name");
            data[i][2] = r.get("email");
            data[i][3] = r.get("application_status");
            data[i][4] = r.get("fee_paid");
        }
        table.setModel(new javax.swing.table.DefaultTableModel(data, cols));
    }
}
