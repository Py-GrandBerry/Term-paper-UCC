package com.mobilemoney.system.gui;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import java.awt.Color;
import java.awt.Font;

public final class AppTheme {
    public static final Color BACKGROUND = new Color(246, 247, 252);
    public static final Color PANEL = Color.WHITE;
    public static final Color PRIMARY = new Color(76, 38, 116);
    public static final Color ACCENT = new Color(16, 126, 122);
    public static final Color TEXT = new Color(35, 39, 50);
    public static final Color MUTED = new Color(92, 101, 118);

    public static final Font TITLE = new Font("Segoe UI", Font.BOLD, 28);
    public static final Font SECTION = new Font("Segoe UI", Font.BOLD, 19);
    public static final Font BODY = new Font("Segoe UI", Font.PLAIN, 15);
    public static final Font BUTTON = new Font("Segoe UI", Font.BOLD, 15);

    private AppTheme() {
    }

    public static JLabel title(String text) {
        JLabel label = new JLabel(text);
        label.setFont(TITLE);
        label.setForeground(PRIMARY);
        return label;
    }

    public static JLabel section(String text) {
        JLabel label = new JLabel(text);
        label.setFont(SECTION);
        label.setForeground(TEXT);
        return label;
    }

    public static void button(JButton button) {
        button.setFont(BUTTON);
        button.setFocusPainted(false);
        button.setOpaque(true);
        button.setContentAreaFilled(true);
        button.setBorderPainted(false);
        button.setBackground(PRIMARY);
        button.setForeground(Color.WHITE);
        button.setBorder(BorderFactory.createEmptyBorder(9, 16, 9, 16));
    }

    public static void accentButton(JButton button) {
        button(button);
        button.setBackground(ACCENT);
        button.setForeground(Color.WHITE);
    }

    public static void pad(JComponent component) {
        component.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));
    }
}
