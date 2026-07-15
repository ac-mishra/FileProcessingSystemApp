package com.smartfile.ui.components;

import com.smartfile.constants.AppColors;
import com.smartfile.constants.AppFonts;

import javax.swing.*;
import java.awt.*;

public class DashboardCard extends ShadowPanel {

    private final JLabel valueLabel;

    public DashboardCard(String title,
                         String value,
                         String icon){

        super(20);

        setBackground(AppColors.CARD);

        setLayout(new BorderLayout());

        setBorder(
                BorderFactory.createEmptyBorder(
                        20,
                        20,
                        20,
                        20));

        JLabel iconLabel =
                new JLabel(icon);

        iconLabel.setFont(
                new Font("Segoe UI Emoji",
                        Font.PLAIN,
                        32));

        JLabel titleLabel =
                new JLabel(title);

        titleLabel.setFont(
                AppFonts.CARD_TITLE);

        titleLabel.setForeground(
                AppColors.SUB_TEXT);

        valueLabel =
                new JLabel(value);

        valueLabel.setFont(
                AppFonts.CARD_VALUE);

        valueLabel.setForeground(
                AppColors.PRIMARY);

        JPanel top =
                new JPanel(new BorderLayout());

        top.setOpaque(false);

        top.add(iconLabel,
                BorderLayout.WEST);

        top.add(titleLabel,
                BorderLayout.SOUTH);

        add(top,
                BorderLayout.NORTH);

        add(valueLabel,
                BorderLayout.CENTER);

    }

    public void setValue(String value){

        valueLabel.setText(value);

    }

}