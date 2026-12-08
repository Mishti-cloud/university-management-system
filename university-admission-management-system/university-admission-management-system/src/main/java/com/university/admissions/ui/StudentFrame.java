package com.university.admissions.ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class StudentFrame extends JFrame {
    public StudentFrame() {
        super("Student Module");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(900, 560);
        setLayout(new BorderLayout());

        add(UITheme.header("Student", "Lookup and register for classes"), BorderLayout.NORTH);

        JPanel top = UITheme.surfacePanel(new GridLayout(0, 2, 8, 8));
        JTextField studentNo = new JTextField();
        UITheme.styleField(studentNo);
        JButton search = UITheme.outlineButton("Lookup");
        top.add(UITheme.formLabel("Student No:")); top.add(studentNo);
        top.add(new JLabel("")); top.add(search);

        JTable classes = new JTable();
        JButton register = UITheme.primaryButton("Register for Selected Class");

        JPanel center = new JPanel(new BorderLayout());
        center.setOpaque(false);
        center.setBorder(new EmptyBorder(8, 16, 16, 16));
        center.add(top, BorderLayout.NORTH);
        center.add(new JScrollPane(classes), BorderLayout.CENTER);
        center.add(register, BorderLayout.SOUTH);

        add(center, BorderLayout.CENTER);

        com.university.admissions.service.StudentService service = new com.university.admissions.service.StudentService();
        search.addActionListener(e -> refreshClasses(classes, service));
        register.addActionListener(e -> {
            int row = classes.getSelectedRow();
            if (row < 0) { JOptionPane.showMessageDialog(this, "Select a class first"); return; }
            String code = (String) classes.getModel().getValueAt(row, 0);
            boolean ok = service.registerForClass(studentNo.getText().trim(), code);
            JOptionPane.showMessageDialog(this, ok ? "Registered" : "Failed to register");
        });
        refreshClasses(classes, service);
    }

    private void refreshClasses(JTable table, com.university.admissions.service.StudentService service) {
        java.util.List<java.util.Map<String, Object>> rows = service.listClasses();
        String[] cols = {"Class Code", "Title", "Credits"};
        Object[][] data = new Object[rows.size()][cols.length];
        for (int i = 0; i < rows.size(); i++) {
            java.util.Map<String, Object> r = rows.get(i);
            data[i][0] = r.get("code");
            data[i][1] = r.get("title");
            data[i][2] = r.get("credits");
        }
        table.setModel(new javax.swing.table.DefaultTableModel(data, cols));
    }
}
