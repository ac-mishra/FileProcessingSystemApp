package com.smartfile.ui.dashboard;

import com.smartfile.constants.AppColors;
import com.smartfile.ui.components.DashboardCard;
import com.smartfile.events.EventBus;
import javax.swing.*;
import java.awt.*;

import static com.smartfile.events.EventType.*;

public class DashboardPanel extends JPanel {

    public DashboardPanel(){

        setBackground(AppColors.BACKGROUND);

        setLayout(new BorderLayout(20,20));

        JButton selectFolderButton = new JButton("Select Folder");
        add(selectFolderButton);
        JPanel cards =
                new JPanel(
                        new GridLayout(
                                1,
                                4,
                                20,
                                20));

        cards.setOpaque(false);

        cards.setBorder(
                BorderFactory.createEmptyBorder(
                        20,
                        20,
                        20,
                        20));

        cards.add(
                new DashboardCard(
                        "Total Files",
                        "0",
                        "📁"));

        cards.add(
                new DashboardCard(
                        "Processed",
                        "0",
                        "✅"));

        cards.add(
                new DashboardCard(
                        "Threads",
                        "0",
                        "🧵"));

        cards.add(
                new DashboardCard(
                        "Memory",
                        "0 MB",
                        "💾"));

        JPanel center =
                new JPanel(
                        new GridLayout(
                                1,
                                2,
                                20,
                                20));

        center.setOpaque(false);

        center.setBorder(
                BorderFactory.createEmptyBorder(
                        0,
                        20,
                        20,
                        20));

        JTextArea logs =
                new JTextArea();

        logs.setEditable(false);

        logs.setText(
                """
                Recent Activity

                Waiting for processing...

                """);

        JTextArea threads =
                new JTextArea();

        threads.setEditable(false);

        threads.setText(
                """
                Thread Monitor

                No active threads.

                """);

        center.add(
                new JScrollPane(logs));

        center.add(
                new JScrollPane(threads));

        add(cards,
                BorderLayout.NORTH);

        add(center,
                BorderLayout.CENTER);
        EventBus.getInstance().register(event -> {

            switch (event.type()) {

                case FILE_PROCESSED -> {
                    // Update dashboard cards
                }

                case PROGRESS_UPDATED -> {
                    // Update progress bar
                }

                case THREAD_STARTED -> {
                    // Update thread table
                }

                default -> {
                }
            }

        });
    }


}