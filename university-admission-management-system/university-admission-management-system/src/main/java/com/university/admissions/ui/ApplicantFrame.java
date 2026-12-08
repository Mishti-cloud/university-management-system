package com.university.admissions.ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class ApplicantFrame extends JFrame {
    public ApplicantFrame() {
        super("Applicant Module");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(900, 560);
        setLayout(new BorderLayout());

        add(UITheme.header("Applicant", "Create and review applications"), BorderLayout.NORTH);

        JPanel form = UITheme.surfacePanel(new GridLayout(0, 2, 8, 8));
        JTextField name = new JTextField();
        JTextField email = new JTextField();
        JTextField phone = new JTextField();
        JTextField program = new JTextField();
        JCheckBox feePaid = new JCheckBox("Admission Fee Paid");
        UITheme.styleField(name);
        UITheme.styleField(email);
        UITheme.styleField(phone);
        UITheme.styleField(program);
        form.add(UITheme.formLabel("Name:")); form.add(name);
        form.add(UITheme.formLabel("Email:")); form.add(email);
        form.add(UITheme.formLabel("Phone:")); form.add(phone);
        form.add(UITheme.formLabel("Program:")); form.add(program);
        form.add(new JLabel("")); form.add(feePaid);

        JButton submit = UITheme.primaryButton("Submit Application");
        JTable table = new JTable();

        JPanel center = new JPanel(new BorderLayout());
        center.setOpaque(false);
        center.setBorder(new EmptyBorder(8, 16, 16, 16));
        center.add(form, BorderLayout.NORTH);
        center.add(new JScrollPane(table), BorderLayout.CENTER);
        center.add(submit, BorderLayout.SOUTH);

        add(center, BorderLayout.CENTER);

        com.university.admissions.service.ApplicantService service = new com.university.admissions.service.ApplicantService();
        submit.addActionListener(e -> {
            boolean ok = service.submitApplicant(name.getText(), email.getText(), phone.getText(), program.getText(), feePaid.isSelected());
            if (ok) {
                JOptionPane.showMessageDialog(this, "Application submitted");
                name.setText(""); email.setText(""); phone.setText(""); program.setText(""); feePaid.setSelected(false);
                refreshApplicants(table, service);
            } else {
                JOptionPane.showMessageDialog(this, "Failed to submit", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        refreshApplicants(table, service);
    }

    private void refreshApplicants(JTable table, com.university.admissions.service.ApplicantService service) {
        java.util.List<java.util.Map<String, Object>> rows = service.listApplicants();
        String[] cols = {"ID", "Name", "Email", "Phone", "Status", "Fee Paid"};
        Object[][] data = new Object[rows.size()][cols.length];
        for (int i = 0; i < rows.size(); i++) {
            java.util.Map<String, Object> r = rows.get(i);
            data[i][0] = r.get("id");
            data[i][1] = r.get("name");
            data[i][2] = r.get("email");
            data[i][3] = r.get("phone");
            data[i][4] = r.get("application_status");
            data[i][5] = r.get("fee_paid");
        }
        table.setModel(new javax.swing.table.DefaultTableModel(data, cols));
    }
}
