package com.smartfile.ui.dashboard;

import javax.swing.*;
import java.awt.*;

public class SettingsPanel extends JPanel {

    public SettingsPanel() {

        setLayout(new BorderLayout());

        JLabel title = new JLabel(
                "Settings",
                SwingConstants.CENTER);

        title.setFont(new Font("Segoe UI", Font.BOLD, 28));

        add(title, BorderLayout.NORTH);

        JCheckBox darkMode =
                new JCheckBox("Enable Dark Mode");

        JPanel panel = new JPanel();

        panel.add(darkMode);

        add(panel, BorderLayout.CENTER);

    }

}