package com.smartfile.ui.dashboard;

import com.smartfile.constants.AppColors;
import com.smartfile.controller.DashboardController;
import com.smartfile.events.EventBus;
import com.smartfile.events.EventType;
import com.smartfile.events.ProcessingEvent;
import com.smartfile.model.ProcessingStats;
import com.smartfile.ui.components.DashboardCard;
import com.smartfile.ui.components.ProgressPanel;
import com.smartfile.ui.charts.ProcessingPieChart;
import javax.swing.*;
import java.awt.*;
import com.smartfile.ui.charts.ProcessingBarChart;
import com.smartfile.ui.monitor.SystemMonitorPanel;
import com.smartfile.service.ReportService;
import java.io.File;

public class DashboardPanel extends JPanel {

    private final DashboardController controller =
            new DashboardController();

    private final JTextArea logs =
            new JTextArea();

    private final JTextArea threads =
            new JTextArea();

    private final ProgressPanel progressPanel =
            new ProgressPanel();

    private DashboardCard totalFilesCard;
    private DashboardCard processedCard;
    private DashboardCard threadsCard;
    private DashboardCard memoryCard;

    private JButton selectFolderButton;
    private final ProcessingPieChart pieChart =
            new ProcessingPieChart();

    private final ProcessingBarChart barChart =
            new ProcessingBarChart();

    private final SystemMonitorPanel systemMonitor =
            new SystemMonitorPanel();
    private final JButton exportTxtButton =
            new JButton("Export TXT");

    private final JButton exportCsvButton =
            new JButton("Export CSV");

    private final JButton exportPdfButton =
            new JButton("Export PDF");

    private final ReportService reportService =
            new ReportService();

    private ProcessingStats lastStats;

    public DashboardPanel() {

        setBackground(AppColors.BACKGROUND);

        setLayout(new BorderLayout(20,20));

        createTopPanel();

        createCenterPanel();

        registerEvents();

        EventBus.getInstance().register(event -> {

            if (event.type() == EventType.PROGRESS_UPDATED) {

                SwingUtilities.invokeLater(() -> {

                    ProcessingStats stats =
                            (ProcessingStats) event.data();

                    progressPanel.updateProgress(
                            stats.getProcessedFiles(),
                            stats.getTotalFiles());

                    totalFilesCard.setValue(
                            String.valueOf(stats.getTotalFiles()));

                    processedCard.setValue(
                            String.valueOf(stats.getProcessedFiles()));

                    pieChart.updateChart(stats);

                    barChart.updateChart(stats);

                });

            }

        });

    }

    private void createTopPanel() {

        JPanel topPanel = new JPanel(new BorderLayout());

        topPanel.setOpaque(false);

        // ================= Buttons =================
        selectFolderButton = new JButton("Select Folder");

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));

        buttons.setOpaque(false);

// Button Colors
        selectFolderButton.setBackground(new Color(52, 152, 219));
        selectFolderButton.setForeground(Color.WHITE);

        exportTxtButton.setBackground(new Color(46, 204, 113));
        exportTxtButton.setForeground(Color.WHITE);

        exportCsvButton.setBackground(new Color(241, 196, 15));
        exportCsvButton.setForeground(Color.WHITE);

        exportPdfButton.setBackground(new Color(231, 76, 60));
        exportPdfButton.setForeground(Color.WHITE);

// Disable export buttons initially
        exportTxtButton.setEnabled(false);
        exportCsvButton.setEnabled(false);
        exportPdfButton.setEnabled(false);

// Add buttons
        buttons.add(selectFolderButton);
        buttons.add(exportTxtButton);
        buttons.add(exportCsvButton);
        buttons.add(exportPdfButton);

        selectFolderButton.putClientProperty("JButton.buttonType", "roundRect");

        exportTxtButton.putClientProperty("JButton.buttonType", "roundRect");

        exportCsvButton.putClientProperty("JButton.buttonType", "roundRect");

        exportPdfButton.putClientProperty("JButton.buttonType", "roundRect");

        topPanel.add(buttons, BorderLayout.EAST);

        // ================= Dashboard Cards =================

        JPanel cards = new JPanel(new GridLayout(1, 4, 20, 20));

        cards.setOpaque(false);

        cards.setBorder(BorderFactory.createEmptyBorder(
                20,
                20,
                20,
                20));

        totalFilesCard = new DashboardCard(
                "Total Files",
                "0",
                "📁");

        processedCard = new DashboardCard(
                "Processed",
                "0",
                "✅");

        threadsCard = new DashboardCard(
                "Threads",
                "0",
                "🧵");

        memoryCard = new DashboardCard(
                "Memory",
                "0 MB",
                "💾");

        cards.add(totalFilesCard);
        cards.add(processedCard);
        cards.add(threadsCard);
        cards.add(memoryCard);

        topPanel.add(cards, BorderLayout.CENTER);

        add(topPanel, BorderLayout.NORTH);

    }

    private void createCenterPanel() {

        JPanel center =
                new JPanel(
                        new GridLayout(
                                1,
                                2,
                                20,
                                20));

        center.setOpaque(false);

        center.setBorder(
                BorderFactory.createEmptyBorder(
                        0,
                        20,
                        20,
                        20));

        logs.setEditable(false);

        logs.setFont(
                new Font(
                        "Consolas",
                        Font.PLAIN,
                        13));

        logs.setText("""
                Recent Activity

                Waiting for processing...
                """);

        threads.setEditable(false);

        threads.setFont(
                new Font(
                        "Consolas",
                        Font.PLAIN,
                        13));

        threads.setText("""
                Thread Monitor

                Waiting...
                """);

        JTabbedPane analyticsTabs =
                new JTabbedPane();

        analyticsTabs.addTab(
                "Pie Chart",
                pieChart);

        analyticsTabs.addTab(
                "Bar Chart",
                barChart);

        JSplitPane split =
                new JSplitPane(
                        JSplitPane.VERTICAL_SPLIT,
                        new JScrollPane(logs),
                        analyticsTabs);


        split.setResizeWeight(0.55);

        center.add(split);

        JTabbedPane rightTabs =
                new JTabbedPane();

        rightTabs.addTab(
                "Threads",
                new JScrollPane(threads));

        rightTabs.addTab(
                "System",
                systemMonitor);

        center.add(rightTabs);
        JPanel body =
                new JPanel(
                        new BorderLayout());

        body.setOpaque(false);

        body.add(
                progressPanel,
                BorderLayout.NORTH);

        body.add(
                center,
                BorderLayout.CENTER);

        add(
                body,
                BorderLayout.CENTER);

    }

    private void registerEvents() {

        selectFolderButton.addActionListener(e -> {

            selectFolderButton.setEnabled(false);

            progressPanel.reset();

            logs.setText("""
=====================================
SMART FILE PROCESSING SYSTEM
=====================================

Starting processing...
""");

            logs.append("Folder selected successfully.\n");
            logs.append("Scanning files...\n");
            logs.append("Initializing worker threads...\n");
            SwingWorker<ProcessingStats, Void> worker =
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

                                    logs.append("Operation Cancelled\n");

                                    selectFolderButton.setEnabled(true);

                                    return;

                                }

                                EventBus.getInstance().publish(
                                        new ProcessingEvent(
                                                EventType.PROCESSING_COMPLETED,
                                                stats));

                                lastStats = stats;

                                exportTxtButton.setEnabled(true);
                                exportCsvButton.setEnabled(true);
                                exportPdfButton.setEnabled(true);

                                updateDashboard(stats);

                            }

                            catch (Exception ex) {

                                JOptionPane.showMessageDialog(
                                        DashboardPanel.this,
                                        ex.getMessage(),
                                        "Error",
                                        JOptionPane.ERROR_MESSAGE);

                            }

                            selectFolderButton.setEnabled(true);

                        }

                    };

            worker.execute();

        });
        exportTxtButton.addActionListener(e -> exportReport("txt"));

        exportCsvButton.addActionListener(e -> exportReport("csv"));

        exportPdfButton.addActionListener(e -> exportReport("pdf"));

    }

    private void updateDashboard(ProcessingStats stats) {

        // ================= Dashboard Cards =================

        totalFilesCard.setValue(
                String.valueOf(stats.getTotalFiles()));

        processedCard.setValue(
                String.valueOf(stats.getProcessedFiles()));

        threadsCard.setValue(
                String.valueOf(
                        Runtime.getRuntime().availableProcessors()));

        long usedMemory =
                (Runtime.getRuntime().totalMemory()
                        - Runtime.getRuntime().freeMemory())
                        / (1024 * 1024);

        memoryCard.setValue(usedMemory + " MB");

        // ================= Progress =================

        progressPanel.updateProgress(
                stats.getProcessedFiles(),
                stats.getTotalFiles());

        logs.append("\nProgress : 100%");

        // ================= Charts =================

        pieChart.updateChart(stats);

        barChart.updateChart(stats);

        // ================= Logs =================

        updateLogs(stats);

        // ================= Thread Monitor =================

        updateThreadMonitor();

        // ================= Success Message =================

        JOptionPane.showMessageDialog(
                DashboardPanel.this,
                """
                Processing Completed Successfully!
    
                Total Files : %d
                Processed   : %d
                Failed      : %d
                """
                        .formatted(
                                stats.getTotalFiles(),
                                stats.getProcessedFiles(),
                                stats.getFailedFiles()),
                "Success",
                JOptionPane.INFORMATION_MESSAGE
        );

    }

    private void updateLogs(ProcessingStats stats) {

        logs.append(
                "=====================================\n");

        logs.append(
                "SMART FILE PROCESSING REPORT\n");

        logs.append(
                "=====================================\n\n");

        logs.append(
                "Total Files      : "
                        + stats.getTotalFiles()
                        + "\n");

        logs.append(
                "Processed Files  : "
                        + stats.getProcessedFiles()
                        + "\n");

        logs.append(
                "Failed Files     : "
                        + stats.getFailedFiles()
                        + "\n");

        logs.append(
                "Average Time     : "
                        + stats.getAverageProcessingTime()
                        + " ms\n");

        logs.append(
                "Total Time       : "
                        + stats.getTotalProcessingTime()
                        + " ms\n");

        logs.append(
                "\nProcessing Finished Successfully.\n");

    }

    private void updateThreadMonitor() {

        StringBuilder builder = new StringBuilder();

        builder.append("=====================================\n");
        builder.append("THREAD MONITOR\n");
        builder.append("=====================================\n\n");

        builder.append("Status            : Completed\n");

        builder.append("CPU Cores         : ")
                .append(Runtime.getRuntime().availableProcessors())
                .append("\n");

        builder.append("Active Threads    : ")
                .append(Thread.activeCount())
                .append("\n");

        long usedMemory =
                (Runtime.getRuntime().totalMemory()
                        - Runtime.getRuntime().freeMemory())
                        / (1024 * 1024);

        long totalMemory =
                Runtime.getRuntime().totalMemory()
                        / (1024 * 1024);

        builder.append("Memory Used       : ")
                .append(usedMemory)
                .append(" MB\n");

        builder.append("Total JVM Memory  : ")
                .append(totalMemory)
                .append(" MB\n");

        builder.append("\n");

        Thread.getAllStackTraces()
                .keySet()
                .stream()
                .sorted((t1, t2) ->
                        t1.getName().compareToIgnoreCase(t2.getName()))
                .forEach(thread -> {

                    builder.append("• ");

                    builder.append(thread.getName());

                    builder.append(" (");

                    builder.append(thread.getState());

                    builder.append(")\n");

                });

        threads.setText(builder.toString());

    }

    private void exportReport(String type) {

        if (lastStats == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Process files first.");

            return;

        }

        JFileChooser chooser =
                new JFileChooser();

        chooser.setSelectedFile(
                new File("ProcessingReport." + type));

        if (chooser.showSaveDialog(this)
                != JFileChooser.APPROVE_OPTION) {

            return;

        }

        try {

            switch (type) {

                case "txt" ->
                        reportService.exportTXT(
                                chooser.getSelectedFile().toPath(),
                                lastStats);

                case "csv" ->
                        reportService.exportCSV(
                                chooser.getSelectedFile().toPath(),
                                lastStats);

                case "pdf" ->
                        reportService.exportPDF(
                                chooser.getSelectedFile().toPath(),
                                lastStats);

            }

            JOptionPane.showMessageDialog(
                    this,
                    "Report exported successfully.");

        }

        catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this,
                    ex.getMessage());

        }

    }

}