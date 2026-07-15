package com.smartfile.ui.splash;

import com.smartfile.ui.dashboard.DashboardFrame;

import javax.swing.*;
import java.awt.*;

public class SplashScreen extends JFrame {

    private final JProgressBar progressBar;

    public SplashScreen() {

        setTitle("Smart File Processing System");

        setSize(700,400);

        setLocationRelativeTo(null);

        setUndecorated(true);

        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel=new JPanel();

        panel.setBackground(Color.WHITE);

        panel.setLayout(new BorderLayout());

        JLabel title=new JLabel(
                "Smart File Processing & Analytics Suite",
                SwingConstants.CENTER);

        title.setFont(new Font("Segoe UI",Font.BOLD,28));

        panel.add(title,BorderLayout.CENTER);

        progressBar=new JProgressBar();

        progressBar.setStringPainted(true);

        panel.add(progressBar,BorderLayout.SOUTH);

        add(panel);

        setVisible(true);

        loadApplication();

    }

    private void loadApplication(){

        Timer timer=new Timer(30,null);

        timer.addActionListener(e->{

            int value=progressBar.getValue();

            progressBar.setValue(value+1);

            if(value>=100){

                timer.stop();

                dispose();

                SwingUtilities.invokeLater(() -> {

                    new DashboardFrame();

                });

            }

        });

        timer.start();

    }

}