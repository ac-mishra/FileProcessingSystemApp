package com.smartfile.ui.dashboard;

import com.smartfile.controller.DashboardController;
import com.smartfile.model.ProcessingStats;
import com.smartfile.ui.components.ProgressPanel;
import com.smartfile.events.EventBus;
import com.smartfile.events.EventType;
import com.smartfile.events.ProcessingEvent;
import javax.swing.*;
import java.awt.*;

public class FileProcessingPanel extends JPanel {

    private final DashboardController controller =
            new DashboardController();

    private final ProgressPanel progressPanel =
            new ProgressPanel();

    private final JTextArea logs =
            new JTextArea();

    private final JButton startButton =
            new JButton("Select Folder & Process");

    public FileProcessingPanel() {

        setLayout(new BorderLayout(20,20));

        setBorder(BorderFactory.createEmptyBorder(
                20,20,20,20));

        JLabel title =
                new JLabel(
                        "File Processing",
                        SwingConstants.CENTER);

        title.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        28));

        JPanel top =
                new JPanel(
                        new BorderLayout());

        top.add(title,
                BorderLayout.CENTER);

        top.add(startButton,
                BorderLayout.EAST);

        add(top,
                BorderLayout.NORTH);

        logs.setEditable(false);

        logs.setFont(
                new Font(
                        "Consolas",
                        Font.PLAIN,
                        13));

        JScrollPane scroll =
                new JScrollPane(logs);

        JPanel center =
                new JPanel(
                        new BorderLayout(15,15));

        center.add(progressPanel,
                BorderLayout.NORTH);

        center.add(scroll,
                BorderLayout.CENTER);

        add(center,
                BorderLayout.CENTER);

        registerEvents();

    }

    private void registerEvents() {

        startButton.addActionListener(e -> {

            startButton.setEnabled(false);

            progressPanel.reset();

            logs.setText("""
========================================
SMART FILE PROCESSING
========================================

Selecting Folder...
""");

            SwingWorker<ProcessingStats,Void> worker =
                    new SwingWorker<>() {

                        @Override
                        protected ProcessingStats doInBackground() {

                            return controller.startProcessing();

                        }

                        @Override
                        protected void done() {

                            try {

                                ProcessingStats stats = get();

                                if (stats == null) {

                                    logs.append("\nOperation Cancelled.");

                                    startButton.setEnabled(true);

                                    return;

                                }

                                EventBus.getInstance().publish(
                                        new ProcessingEvent(
                                                EventType.PROCESSING_COMPLETED,
                                                stats));
                                progressPanel.updateProgress(
                                        stats.getProcessedFiles(),
                                        stats.getTotalFiles());
                                logs.append("""

Scanning Completed

========================================
""");

                                logs.append(
                                        "\nTotal Files : "
                                                + stats.getTotalFiles());

                                logs.append(
                                        "\nProcessed : "
                                                + stats.getProcessedFiles());

                                logs.append(
                                        "\nFailed : "
                                                + stats.getFailedFiles());

                                logs.append(
                                        "\nAverage Time : "
                                                + stats.getAverageProcessingTime()
                                                + " ms");

                                logs.append(
                                        "\nTotal Time : "
                                                + stats.getTotalProcessingTime()
                                                + " ms");

                                JOptionPane.showMessageDialog(

                                        FileProcessingPanel.this,

                                        "Processing Completed Successfully!"

                                );

                            }

                            catch(Exception ex){

                                JOptionPane.showMessageDialog(

                                        FileProcessingPanel.this,

                                        ex.getMessage(),

                                        "Error",

                                        JOptionPane.ERROR_MESSAGE

                                );

                            }

                            startButton.setEnabled(true);

                        }

                    };

            worker.execute();

        });

    }

}