package com.university.admissions.ui;

import com.university.admissions.service.VisitorService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;
import java.util.Map;

public class VisitorFrame extends JFrame {
    private final VisitorService service = new VisitorService();

    public VisitorFrame() {
        super("Visitor Module");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(900, 560);
        setLayout(new BorderLayout());

        add(UITheme.header("Visitor", "Capture prospective student inquiries"), BorderLayout.NORTH);

        JPanel form = UITheme.surfacePanel(new GridLayout(0, 2, 8, 8));
        JTextField name = new JTextField();
        JTextField email = new JTextField();
        JTextField phone = new JTextField();
        JTextField info = new JTextField();
        UITheme.styleField(name);
        UITheme.styleField(email);
        UITheme.styleField(phone);
        UITheme.styleField(info);
        form.add(UITheme.formLabel("Name:")); form.add(name);
        form.add(UITheme.formLabel("Email:")); form.add(email);
        form.add(UITheme.formLabel("Phone:")); form.add(phone);
        form.add(UITheme.formLabel("Requested Info:")); form.add(info);

        JButton save = UITheme.primaryButton("Save Visitor");
        JTable table = new JTable();

        JPanel center = new JPanel(new BorderLayout());
        center.setOpaque(false);
        center.setBorder(new EmptyBorder(8, 16, 16, 16));
        center.add(form, BorderLayout.NORTH);
        center.add(new JScrollPane(table), BorderLayout.CENTER);
        center.add(save, BorderLayout.SOUTH);
        add(center, BorderLayout.CENTER);

        save.addActionListener(e -> {
            boolean ok = service.createVisitor(name.getText(), email.getText(), phone.getText(), info.getText());
            if (ok) {
                JOptionPane.showMessageDialog(this, "Saved");
                refresh(table);
                name.setText(""); email.setText(""); phone.setText(""); info.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Failed to save", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        refresh(table);
    }

    private void refresh(JTable table) {
        List<Map<String, Object>> rows = service.listVisitors();
        String[] cols = {"ID", "Name", "Email", "Phone", "Requested Info"};
        Object[][] data = new Object[rows.size()][cols.length];
        for (int i = 0; i < rows.size(); i++) {
            Map<String, Object> r = rows.get(i);
            data[i][0] = r.get("id");
            data[i][1] = r.get("name");
            data[i][2] = r.get("email");
            data[i][3] = r.get("phone");
            data[i][4] = r.get("requested_info");
        }
        table.setModel(new javax.swing.table.DefaultTableModel(data, cols));
    }
}
