package com.smartfile.ui.dashboard;

import com.smartfile.model.ProcessingStats;
import com.smartfile.events.EventBus;
import com.smartfile.events.EventType;
import com.smartfile.model.ProcessingStats;
import javax.swing.*;
import java.awt.*;

public class BenchmarkPanel extends JPanel {

    private final JTextArea report =
            new JTextArea();


    public BenchmarkPanel() {

        setLayout(new BorderLayout(20,20));

        setBorder(BorderFactory.createEmptyBorder(
                20,20,20,20));

        JLabel title =
                new JLabel(
                        "Performance Benchmark",
                        SwingConstants.CENTER);

        title.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        28));

        add(title, BorderLayout.NORTH);

        report.setEditable(false);

        report.setFont(
                new Font(
                        "Consolas",
                        Font.PLAIN,
                        14));

        add(new JScrollPane(report),
                BorderLayout.CENTER);

        EventBus.getInstance().register(event -> {

            if (event.type() == EventType.PROCESSING_COMPLETED) {

                SwingUtilities.invokeLater(() -> {

                    ProcessingStats stats =
                            (ProcessingStats) event.data();

                    refresh(stats);

                });

            }

        });

    }

    private void refresh(ProcessingStats stats) {

        report.setText("""
Performance Benchmark
====================================

Total Files        : %d
Processed Files    : %d
Failed Files       : %d

Average Time       : %d ms
Total Time         : %d ms

CPU Cores          : %d
Active Threads     : %d

Memory Used        : %d MB
"""
                .formatted(

                        stats.getTotalFiles(),

                        stats.getProcessedFiles(),

                        stats.getFailedFiles(),

                        stats.getAverageProcessingTime(),

                        stats.getTotalProcessingTime(),

                        Runtime.getRuntime().availableProcessors(),

                        Thread.activeCount(),

                        (Runtime.getRuntime().totalMemory()
                                - Runtime.getRuntime().freeMemory())
                                / (1024 * 1024)

                ));

    }

}