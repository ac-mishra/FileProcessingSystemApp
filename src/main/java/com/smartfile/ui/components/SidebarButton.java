package com.smartfile.ui.components;

import com.smartfile.constants.AppColors;
import com.smartfile.constants.AppFonts;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class SidebarButton extends JButton {

    public SidebarButton(String text, String icon) {

        super(icon + "   " + text);

        setHorizontalAlignment(SwingConstants.LEFT);

        setFont(AppFonts.NORMAL);

        setForeground(Color.WHITE);

        setBackground(AppColors.SIDEBAR);

        setFocusPainted(false);

        setBorder(new EmptyBorder(12,20,12,20));

        setCursor(new Cursor(Cursor.HAND_CURSOR));

        setContentAreaFilled(false);

        setOpaque(false);

    }

    @Override
    protected void paintComponent(Graphics g) {

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        if(getModel().isPressed())
            g2.setColor(AppColors.PRIMARY_DARK);

        else if(getModel().isRollover())
            g2.setColor(AppColors.PRIMARY);

        else
            g2.setColor(AppColors.SIDEBAR);

        g2.fillRoundRect(
                5,
                2,
                getWidth()-10,
                getHeight()-4,
                15,
                15);

        g2.dispose();

        super.paintComponent(g);

    }

}