package com.smartfile.ui.charts;

import com.smartfile.model.ProcessingStats;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.general.DefaultPieDataset;

import javax.swing.*;
import java.awt.*;

public class ProcessingPieChart extends JPanel {

    private final DefaultPieDataset<String> dataset;

    public ProcessingPieChart() {

        setLayout(new BorderLayout());

        dataset = new DefaultPieDataset<>();

        dataset.setValue("Processed", 0);

        dataset.setValue("Failed", 0);

        JFreeChart chart = ChartFactory.createPieChart(

                "Processing Summary",

                dataset,

                true,

                true,

                false

        );

        ChartPanel panel = new ChartPanel(chart);

        add(panel, BorderLayout.CENTER);

    }

    public void updateChart(ProcessingStats stats) {

        dataset.setValue(
                "Processed",
                stats.getProcessedFiles());

        dataset.setValue(
                "Failed",
                stats.getFailedFiles());

    }

}