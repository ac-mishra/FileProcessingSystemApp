package com.smartfile.ui.dashboard;

import com.smartfile.constants.AppColors;
import com.smartfile.constants.AppFonts;
import com.smartfile.constants.UIConstants;
import com.smartfile.ui.components.SidebarButton;

import javax.swing.*;
import java.awt.*;

public class Sidebar extends JPanel {

    public Sidebar(){

        setPreferredSize(
                new Dimension(
                        UIConstants.SIDEBAR_WIDTH,
                        0));

        setBackground(AppColors.SIDEBAR);

        setLayout(new BorderLayout());

        JLabel logo =
                new JLabel(" SMART FILE");

        logo.setForeground(Color.WHITE);

        logo.setFont(AppFonts.HEADING);

        logo.setBorder(
                BorderFactory.createEmptyBorder(
                        25,
                        20,
                        25,
                        20));

        add(logo,BorderLayout.NORTH);

        JPanel menu = new JPanel();

        menu.setOpaque(false);

        menu.setLayout(
                new GridLayout(
                        10,
                        1,
                        0,
                        8));

        menu.setBorder(
                BorderFactory.createEmptyBorder(
                        20,
                        10,
                        20,
                        10));

        menu.add(new SidebarButton("Dashboard","🏠"));

        menu.add(new SidebarButton("File Processing","📂"));

        menu.add(new SidebarButton("Thread Monitor","🧵"));

        menu.add(new SidebarButton("Analytics","📊"));

        menu.add(new SidebarButton("Benchmark","📈"));

        menu.add(new SidebarButton("Reports","📑"));

        menu.add(new SidebarButton("Settings","⚙"));

        menu.add(new SidebarButton("About","ℹ"));

        add(menu,BorderLayout.CENTER);

    }

}