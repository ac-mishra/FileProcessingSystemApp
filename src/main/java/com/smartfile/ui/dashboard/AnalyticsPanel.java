package com.smartfile.ui.dashboard;

import com.smartfile.events.EventBus;
import com.smartfile.events.EventType;
import com.smartfile.model.ProcessingStats;
import com.smartfile.ui.charts.ProcessingBarChart;
import com.smartfile.ui.charts.ProcessingPieChart;

import javax.swing.*;
import java.awt.*;

public class AnalyticsPanel extends JPanel {

    private final ProcessingPieChart pieChart =
            new ProcessingPieChart();

    private final ProcessingBarChart barChart =
            new ProcessingBarChart();

    public AnalyticsPanel() {

        setLayout(new BorderLayout(20,20));

        setBorder(BorderFactory.createEmptyBorder(
                20,20,20,20));

        JLabel title =
                new JLabel(
                        "Analytics Dashboard",
                        SwingConstants.CENTER);

        title.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        28));

        add(title, BorderLayout.NORTH);

        JPanel charts =
                new JPanel(
                        new GridLayout(1,2,20,20));

        charts.add(pieChart);

        charts.add(barChart);

        add(charts, BorderLayout.CENTER);

        EventBus.getInstance().register(event -> {

            if (event.type() == EventType.PROGRESS_UPDATED
                    || event.type() == EventType.PROCESSING_COMPLETED) {

                SwingUtilities.invokeLater(() -> {

                    ProcessingStats stats =
                            (ProcessingStats) event.data();

                    updateCharts(stats);

                });

            }

        });
    }

    public void updateCharts(com.smartfile.model.ProcessingStats stats){

        pieChart.updateChart(stats);

        barChart.updateChart(stats);

    }

}