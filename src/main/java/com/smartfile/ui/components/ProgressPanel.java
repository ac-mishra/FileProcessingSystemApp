package com.smartfile.ui.components;

import com.smartfile.constants.AppColors;
import com.smartfile.constants.AppFonts;

import javax.swing.*;
import java.awt.*;

public class ProgressPanel extends ShadowPanel {

    private final JProgressBar progressBar;

    private final JLabel percentageLabel;

    private final JLabel statusLabel;

    public ProgressPanel() {

        super(20);

        setLayout(new BorderLayout(15,15));

        setBackground(AppColors.CARD);

        setBorder(BorderFactory.createEmptyBorder(
                20,
                20,
                20,
                20));

        JLabel title =
                new JLabel("Processing Progress");

        title.setFont(AppFonts.CARD_TITLE);

        progressBar =
                new JProgressBar(0,100);

        progressBar.setStringPainted(true);

        progressBar.setValue(0);

        percentageLabel =
                new JLabel("0 %");

        percentageLabel.setFont(AppFonts.CARD_VALUE);

        percentageLabel.setHorizontalAlignment(
                SwingConstants.RIGHT);

        statusLabel =
                new JLabel("Waiting...");

        statusLabel.setForeground(
                AppColors.SUB_TEXT);

        JPanel top =
                new JPanel(new BorderLayout());

        top.setOpaque(false);

        top.add(title,BorderLayout.WEST);

        top.add(percentageLabel,BorderLayout.EAST);

        add(top,BorderLayout.NORTH);

        add(progressBar,BorderLayout.CENTER);

        add(statusLabel,BorderLayout.SOUTH);

    }

    public void updateProgress(int processed,int total){

        int percent = total==0 ? 0 :
                (processed*100)/total;

        progressBar.setValue(percent);

        percentageLabel.setText(percent+" %");

        statusLabel.setText(
                processed+" / "+total+" Files Processed");

    }

    public void reset(){

        progressBar.setValue(0);

        percentageLabel.setText("0 %");

        statusLabel.setText("Waiting...");

    }

}