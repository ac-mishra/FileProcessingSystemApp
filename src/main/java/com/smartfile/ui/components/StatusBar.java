package com.smartfile.ui.components;

import com.smartfile.constants.AppColors;

import javax.swing.*;
import java.awt.*;

public class StatusBar extends JPanel {

    private final JLabel status;

    public StatusBar() {

        setLayout(new BorderLayout());

        setBackground(Color.white);

        status=new JLabel(" Ready");

        JLabel version=new JLabel("Version 1.0");

        add(status,BorderLayout.WEST);

        add(version,BorderLayout.EAST);

        setBorder(BorderFactory.createMatteBorder(
                1,
                0,
                0,
                0,
                AppColors.BACKGROUND));

    }

    public void setStatus(String text){

        status.setText(" "+text);

    }

}