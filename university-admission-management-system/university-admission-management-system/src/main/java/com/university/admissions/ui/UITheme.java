package com.university.admissions.ui;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.util.Enumeration;

public final class UITheme {
    private UITheme() {}

    public static final Color BG = new Color(0xF8FAFC);
    public static final Color SURFACE = Color.WHITE;
    public static final Color SURFACE_BORDER = new Color(0xE5E7EB);
    public static final Color PRIMARY = new Color(0x2563EB); // Blue 600
    public static final Color PRIMARY_DARK = new Color(0x1E40AF);
    public static final Color TEXT = new Color(0x111827);
    public static final Color MUTED = new Color(0x6B7280);
    public static final Color ROW_ALT = new Color(0xF3F4F6);

    public static final Font BASE_FONT = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font TITLE_FONT = BASE_FONT.deriveFont(Font.BOLD, 22f);
    public static final Font SUBTITLE_FONT = BASE_FONT.deriveFont(Font.PLAIN, 12f);
    public static final Font BUTTON_FONT = BASE_FONT.deriveFont(Font.BOLD, 13f);

    public static void init() {
        // Set global default font
        setGlobalFont(BASE_FONT);
        // Common UI defaults
        UIManager.put("Panel.background", BG);
        UIManager.put("OptionPane.messageFont", BASE_FONT);
        UIManager.put("OptionPane.buttonFont", BUTTON_FONT);
        UIManager.put("Button.font", BUTTON_FONT);
        UIManager.put("Label.foreground", TEXT);
        UIManager.put("Table.showVerticalLines", Boolean.FALSE);
        UIManager.put("Table.showHorizontalLines", Boolean.FALSE);
    }

    private static void setGlobalFont(Font f) {
        Enumeration<Object> keys = UIManager.getDefaults().keys();
        while (keys.hasMoreElements()) {
            Object key = keys.nextElement();
            Object val = UIManager.get(key);
            if (val instanceof Font) {
                UIManager.put(key, f);
            }
        }
    }

    public static JPanel header(String title, String subtitle) {
        JPanel p = new JPanel(new BorderLayout());
        p.setOpaque(true);
        p.setBackground(BG);
        p.setBorder(new EmptyBorder(16, 16, 8, 16));
        JLabel t = new JLabel(title);
        t.setFont(TITLE_FONT);
        t.setForeground(TEXT);
        JLabel s = new JLabel(subtitle);
        s.setFont(SUBTITLE_FONT);
        s.setForeground(MUTED);
        p.add(t, BorderLayout.NORTH);
        p.add(s, BorderLayout.SOUTH);
        return p;
    }

    public static JPanel surfacePanel(LayoutManager layout) {
        JPanel p = new JPanel(layout) {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                // subtle top gradient
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setPaint(new GradientPaint(0, 0, new Color(255,255,255), 0, getHeight(), new Color(250,250,250)));
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
            }
        };
        p.setOpaque(true);
        p.setBackground(SURFACE);
        p.setBorder(new CompoundBorder(new LineBorder(SURFACE_BORDER), new EmptyBorder(16, 16, 16, 16)));
        return p;
    }

    public static JButton primaryButton(String text) {
        JButton b = new JButton(text);
        stylePrimaryButton(b);
        return b;
    }

    public static void stylePrimaryButton(AbstractButton b) {
        b.setFont(BUTTON_FONT);
        b.setBackground(PRIMARY);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setOpaque(true);
        b.setBorder(new EmptyBorder(8, 16, 8, 16));
    }

    public static JButton outlineButton(String text) {
        JButton b = new JButton(text);
        styleOutlineButton(b);
        return b;
    }

    public static void styleTable(JTable table) {
        table.setShowGrid(false);
        table.setRowHeight(28);
        table.setFillsViewportHeight(true);
        table.setSelectionBackground(new Color(0xDBEAFE));
        table.setSelectionForeground(TEXT);
        table.getTableHeader().setFont(BUTTON_FONT);
        table.getTableHeader().setReorderingAllowed(false);
        table.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable tbl, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(tbl, value, isSelected, hasFocus, row, column);
                if (!isSelected) c.setBackground((row % 2 == 0) ? Color.WHITE : ROW_ALT);
                setBorder(new EmptyBorder(4, 8, 4, 8));
                return c;
            }
        });
    }

    public static void styleOutlineButton(AbstractButton b) {
        b.setFont(BUTTON_FONT);
        b.setBackground(SURFACE);
        b.setForeground(PRIMARY);
        b.setFocusPainted(false);
        b.setOpaque(true);
        b.setBorder(new CompoundBorder(new LineBorder(PRIMARY), new EmptyBorder(7, 15, 7, 15)));
    }

    public static JLabel formLabel(String text) {
        JLabel l = new JLabel(text);
        l.setForeground(TEXT);
        return l;
    }

    public static void styleField(JComponent c) {
        c.setBorder(new CompoundBorder(new LineBorder(new Color(0xD1D5DB)), new EmptyBorder(6, 8, 6, 8)));
        c.setBackground(Color.WHITE);
    }
}
