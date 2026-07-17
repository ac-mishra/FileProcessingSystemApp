package com.smartfile.ui.charts;

import com.smartfile.model.ProcessingStats;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;

import javax.swing.*;
import java.awt.*;

public class ProcessingBarChart extends JPanel {

    private final DefaultCategoryDataset dataset;

    public ProcessingBarChart() {

        setLayout(new BorderLayout());

        dataset = new DefaultCategoryDataset();

        dataset.addValue(0, "Files", "Total");
        dataset.addValue(0, "Files", "Processed");
        dataset.addValue(0, "Files", "Failed");

        JFreeChart chart =
                ChartFactory.createBarChart(

                        "File Statistics",

                        "Category",

                        "Count",

                        dataset

                );

        ChartPanel panel = new ChartPanel(chart);

        add(panel, BorderLayout.CENTER);

    }

    public void updateChart(ProcessingStats stats) {

        dataset.setValue(
                stats.getTotalFiles(),
                "Files",
                "Total");

        dataset.setValue(
                stats.getProcessedFiles(),
                "Files",
                "Processed");

        dataset.setValue(
                stats.getFailedFiles(),
                "Files",
                "Failed");

    }

}