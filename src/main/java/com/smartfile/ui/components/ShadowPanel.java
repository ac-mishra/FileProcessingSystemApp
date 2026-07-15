package com.smartfile.ui.components;

import javax.swing.*;
import java.awt.*;

public class ShadowPanel extends JPanel {

    private final int radius;

    public ShadowPanel(int radius) {

        this.radius = radius;

        setOpaque(false);

    }

    @Override
    protected void paintComponent(Graphics g) {

        Graphics2D g2=(Graphics2D)g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        // Shadow

        g2.setColor(new Color(0,0,0,20));

        g2.fillRoundRect(
                8,
                8,
                getWidth()-12,
                getHeight()-12,
                radius,
                radius);

        // Card

        g2.setColor(getBackground());

        g2.fillRoundRect(
                0,
                0,
                getWidth()-12,
                getHeight()-12,
                radius,
                radius);

        g2.dispose();

        super.paintComponent(g);

    }

}