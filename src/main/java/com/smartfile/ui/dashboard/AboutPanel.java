package com.smartfile.ui.dashboard;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class AboutPanel extends JPanel {

    public AboutPanel() {

        setLayout(new BorderLayout());
        setBackground(Color.WHITE);

        JLabel title = new JLabel(
                "📁 SMART FILE PROCESSING & ANALYTICS SUITE",
                SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 30));
        title.setBorder(new EmptyBorder(20, 10, 10, 10));

        add(title, BorderLayout.NORTH);

        JTextArea about = new JTextArea();

        about.setEditable(false);
        about.setOpaque(false);
        about.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        about.setBorder(new EmptyBorder(20, 40, 20, 40));

        about.setText("""
============================================================
          SMART FILE PROCESSING & ANALYTICS SUITE
============================================================

Version      : 1.0

Developer    : Amrit

============================================================
PROJECT DESCRIPTION
============================================================

Smart File Processing & Analytics Suite is a Java Swing
desktop application designed to perform high-performance
multithreaded file processing, analytics, benchmarking,
and report generation.

The application demonstrates the use of Java Core
concepts including multithreading, collections,
file handling, concurrency, charts, and modern UI design.

============================================================
TECHNOLOGIES USED
============================================================

• Core Java
• Java Swing
• Multithreading
• Executor Framework
• File I/O
• JFreeChart
• FlatLaf
• Maven
• OOP Concepts

============================================================
PROJECT MODULES
============================================================

► Dashboard

► File Processing

► Analytics

► Thread Monitor

► Benchmark

► Reports

► Settings

► About

============================================================
KEY FEATURES
============================================================

✓ High-Speed Parallel File Processing

✓ Interactive Dashboard

✓ File Analytics (Pie & Bar Charts)

✓ Performance Benchmarking

✓ Thread Monitoring

✓ TXT Report Export

✓ CSV Report Export

✓ PDF Report Export

✓ Modern FlatLaf User Interface

============================================================
LEARNING OUTCOMES
============================================================

• Java Swing GUI Development

• Multithreading & Concurrency

• Executor Framework

• File Processing

• Data Visualization

• Report Generation

• Performance Monitoring

============================================================
COPYRIGHT
============================================================

© 2026 Smart File Processing & Analytics Suite


============================================================
""");

        JScrollPane scroll = new JScrollPane(about);
        scroll.setBorder(null);

        add(scroll, BorderLayout.CENTER);
    }
}