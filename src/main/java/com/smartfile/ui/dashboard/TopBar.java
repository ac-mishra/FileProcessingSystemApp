package com.smartfile.ui.dashboard;

import com.smartfile.constants.AppColors;
import com.smartfile.constants.AppFonts;
import com.smartfile.constants.UIConstants;
import com.smartfile.ui.components.ClockLabel;

import javax.swing.*;
import java.awt.*;

public class TopBar extends JPanel {

    public TopBar() {

        setPreferredSize(new Dimension(
                0,
                UIConstants.TOPBAR_HEIGHT));

        setBackground(Color.WHITE);

        setLayout(new BorderLayout());

        // Left Title
        JLabel title = new JLabel("Dashboard");
        title.setFont(AppFonts.HEADING);
        title.setBorder(BorderFactory.createEmptyBorder(0,20,0,0));

        add(title, BorderLayout.WEST);

        // Right Panel
        JPanel right = new JPanel(new FlowLayout(
                FlowLayout.RIGHT,
                15,
                15));

        right.setOpaque(false);

        // Live Clock
        ClockLabel clock = new ClockLabel();

        // Buttons
        JButton notification = new JButton("🔔");
        JButton settings = new JButton("⚙");
        JButton profile = new JButton("👤");

        notification.setFocusable(false);
        settings.setFocusable(false);
        profile.setFocusable(false);

        right.add(clock);
        right.add(notification);
        right.add(settings);
        right.add(profile);

        add(right, BorderLayout.EAST);

        setBorder(BorderFactory.createMatteBorder(
                0,
                0,
                1,
                0,
                AppColors.BACKGROUND));

    }
}