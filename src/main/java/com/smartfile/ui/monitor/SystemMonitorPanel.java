package com.smartfile.ui.monitor;

import com.smartfile.constants.AppColors;
import com.smartfile.constants.AppFonts;
import com.smartfile.ui.components.ShadowPanel;

import javax.swing.*;
import java.awt.*;

public class SystemMonitorPanel extends ShadowPanel {

    private final JProgressBar memoryBar;
    private final JLabel memoryLabel;

    private final JLabel cpuLabel;

    private final JLabel threadLabel;

    private final Timer timer;

    public SystemMonitorPanel() {

        super(20);

        setLayout(new GridLayout(3,1,15,15));

        setBackground(AppColors.CARD);

        setBorder(BorderFactory.createEmptyBorder(
                20,20,20,20));

        memoryLabel =
                new JLabel();

        memoryLabel.setFont(AppFonts.CARD_TITLE);

        memoryBar =
                new JProgressBar(0,100);

        memoryBar.setStringPainted(true);

        cpuLabel =
                new JLabel();

        cpuLabel.setFont(AppFonts.CARD_TITLE);

        threadLabel =
                new JLabel();

        threadLabel.setFont(AppFonts.CARD_TITLE);

        add(memoryLabel);

        add(memoryBar);

        add(cpuLabel);

        add(threadLabel);

        timer =
                new Timer(1000,e->refresh());

        timer.start();

        refresh();

    }

    private void refresh(){

        Runtime runtime =
                Runtime.getRuntime();

        long total =
                runtime.totalMemory()/(1024*1024);

        long free =
                runtime.freeMemory()/(1024*1024);

        long used =
                total-free;

        int percent =
                (int)((used*100)/total);

        memoryBar.setValue(percent);

        memoryLabel.setText(
                "Memory : "
                        +used
                        +" MB / "
                        +total
                        +" MB");

        cpuLabel.setText(
                "CPU Cores : "
                        +runtime.availableProcessors());

        threadLabel.setText(
                "Active Threads : "
                        +Thread.activeCount());

    }

}