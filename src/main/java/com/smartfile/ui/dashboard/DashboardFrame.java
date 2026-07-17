package com.smartfile.ui.dashboard;

import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {

    private static final CardLayout cardLayout = new CardLayout();

    private static final JPanel contentPanel =
            new JPanel(cardLayout);

    public DashboardFrame() {

        setTitle("Smart File Processing & Analytics Suite");

        setExtendedState(JFrame.MAXIMIZED_BOTH);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        add(new Sidebar(), BorderLayout.WEST);

        contentPanel.add(new DashboardPanel(), "Dashboard");
        contentPanel.add(new FileProcessingPanel(), "File Processing");
        contentPanel.add(new ThreadMonitorPanel(), "Thread Monitor");
        contentPanel.add(new AnalyticsPanel(), "Analytics");
        contentPanel.add(new BenchmarkPanel(), "Benchmark");
        contentPanel.add(new ReportsPanel(), "Reports");
        contentPanel.add(new SettingsPanel(), "Settings");
        contentPanel.add(new AboutPanel(), "About");

        JPanel main = new JPanel(new BorderLayout());

        main.add(new TopBar(), BorderLayout.NORTH);

        main.add(contentPanel, BorderLayout.CENTER);

        add(main, BorderLayout.CENTER);

        setLocationRelativeTo(null);

        setVisible(true);

    }

    public static void showPage(String page) {

        cardLayout.show(contentPanel, page);

    }

}