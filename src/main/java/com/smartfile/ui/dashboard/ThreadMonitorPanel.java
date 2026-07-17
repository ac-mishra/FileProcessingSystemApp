package com.smartfile.ui.dashboard;

import com.smartfile.ui.monitor.SystemMonitorPanel;

import javax.swing.*;
import java.awt.*;

public class ThreadMonitorPanel extends JPanel {

    private final JTextArea threadArea =
            new JTextArea();

    private final SystemMonitorPanel systemMonitor =
            new SystemMonitorPanel();

    public ThreadMonitorPanel() {

        setLayout(new BorderLayout(20,20));

        setBorder(BorderFactory.createEmptyBorder(
                20,20,20,20));

        JLabel title =
                new JLabel(
                        "Thread Monitor",
                        SwingConstants.CENTER);

        title.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        28));

        add(title, BorderLayout.NORTH);

        threadArea.setEditable(false);

        threadArea.setFont(
                new Font(
                        "Consolas",
                        Font.PLAIN,
                        13));

        JScrollPane scroll =
                new JScrollPane(threadArea);

        JSplitPane split =
                new JSplitPane(
                        JSplitPane.HORIZONTAL_SPLIT,
                        scroll,
                        systemMonitor);

        split.setResizeWeight(0.55);

        add(split, BorderLayout.CENTER);

        Timer timer =
                new Timer(1000, e -> refreshThreads());

        timer.start();

        refreshThreads();

    }

    private void refreshThreads() {

        StringBuilder builder =
                new StringBuilder();

        builder.append("ACTIVE THREADS\n");
        builder.append("===========================\n\n");

        Thread.getAllStackTraces()
                .keySet()
                .stream()
                .sorted((t1,t2) ->
                        t1.getName()
                                .compareToIgnoreCase(
                                        t2.getName()))
                .forEach(thread -> {

                    builder.append(thread.getName());

                    builder.append("  [");

                    builder.append(thread.getState());

                    builder.append("]\n");

                });

        threadArea.setText(builder.toString());

    }

}