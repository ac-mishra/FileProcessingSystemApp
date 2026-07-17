package com.smartfile.ui.dashboard;

import com.smartfile.constants.AppColors;
import com.smartfile.constants.AppFonts;
import com.smartfile.constants.UIConstants;
import com.smartfile.ui.components.SidebarButton;

import javax.swing.*;
import java.awt.*;

public class Sidebar extends JPanel {

    public Sidebar() {

        setPreferredSize(
                new Dimension(
                        UIConstants.SIDEBAR_WIDTH,
                        0));

        setBackground(AppColors.SIDEBAR);

        setLayout(new BorderLayout());

        JLabel logo =
                new JLabel(" SMART FILE");

        logo.setForeground(Color.WHITE);

        logo.setFont(AppFonts.HEADING);

        logo.setBorder(
                BorderFactory.createEmptyBorder(
                        25,
                        20,
                        25,
                        20));

        add(logo, BorderLayout.NORTH);

        JPanel menu = new JPanel();

        menu.setOpaque(false);

        menu.setLayout(
                new GridLayout(
                        10,
                        1,
                        0,
                        8));

        menu.setBorder(
                BorderFactory.createEmptyBorder(
                        20,
                        10,
                        20,
                        10));

        SidebarButton dashboard =
                new SidebarButton("Dashboard", "🏠");

        SidebarButton processing =
                new SidebarButton("File Processing", "📂");

        SidebarButton thread =
                new SidebarButton("Thread Monitor", "🧵");

        SidebarButton analytics =
                new SidebarButton("Analytics", "📊");

        SidebarButton benchmark =
                new SidebarButton("Benchmark", "📈");

        SidebarButton reports =
                new SidebarButton("Reports", "📑");

        SidebarButton settings =
                new SidebarButton("Settings", "⚙");

        SidebarButton about =
                new SidebarButton("About", "ℹ");

        dashboard.addActionListener(e ->
                DashboardFrame.showPage("Dashboard"));

        processing.addActionListener(e ->
                DashboardFrame.showPage("File Processing"));

        thread.addActionListener(e ->
                DashboardFrame.showPage("Thread Monitor"));

        analytics.addActionListener(e ->
                DashboardFrame.showPage("Analytics"));

        benchmark.addActionListener(e ->
                DashboardFrame.showPage("Benchmark"));

        reports.addActionListener(e ->
                DashboardFrame.showPage("Reports"));

        settings.addActionListener(e ->
                DashboardFrame.showPage("Settings"));

        about.addActionListener(e ->
                DashboardFrame.showPage("About"));

        menu.add(dashboard);
        menu.add(processing);
        menu.add(thread);
        menu.add(analytics);
        menu.add(benchmark);
        menu.add(reports);
        menu.add(settings);
        menu.add(about);

        add(menu, BorderLayout.CENTER);

    }

}