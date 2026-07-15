package com.smartfile.ui.dashboard;

import javax.swing.*;
import java.awt.*;

public class DashboardFrame extends JFrame {

    public DashboardFrame(){

        setTitle("Smart File Processing & Analytics Suite");

        setExtendedState(JFrame.MAXIMIZED_BOTH);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        add(new Sidebar(),BorderLayout.WEST);

        JPanel content = new JPanel(new BorderLayout());

        content.add(new TopBar(),BorderLayout.NORTH);

        content.add(new DashboardPanel(),BorderLayout.CENTER);

        add(content,BorderLayout.CENTER);

        setLocationRelativeTo(null);

        setVisible(true);

    }

}