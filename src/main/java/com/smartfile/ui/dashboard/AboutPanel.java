package com.smartfile.ui.dashboard;

import javax.swing.*;
import java.awt.*;

public class AboutPanel extends JPanel {

    public AboutPanel() {

        setLayout(new BorderLayout());

        JLabel title = new JLabel(
                "About",
                SwingConstants.CENTER);

        title.setFont(new Font("Segoe UI", Font.BOLD, 28));

        add(title, BorderLayout.NORTH);

        JTextArea area = new JTextArea();

        area.setEditable(false);

        area.setText("""
                Smart File Processing & Analytics Suite

                Version : 1.0

                Developed using

                • Core Java
                • Swing
                • Multithreading
                • JFreeChart
                • FlatLaf
                """);

        add(new JScrollPane(area), BorderLayout.CENTER);

    }

}