package com.smartfile.ui.components;

import javax.swing.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class ClockLabel extends JLabel {

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("HH:mm:ss");

    public ClockLabel() {

        setTime();

        Timer timer = new Timer(1000, e -> setTime());

        timer.start();

    }

    private void setTime() {

        setText(LocalTime.now().format(FORMATTER));

    }

}