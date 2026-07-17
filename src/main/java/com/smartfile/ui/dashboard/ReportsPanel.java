package com.smartfile.ui.dashboard;

import com.smartfile.events.EventBus;
import com.smartfile.events.EventType;
import com.smartfile.model.ProcessingStats;
import com.smartfile.service.ReportService;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class ReportsPanel extends JPanel {

    private final JButton txtButton =
            new JButton("Export TXT");

    private final JButton csvButton =
            new JButton("Export CSV");

    private final JButton pdfButton =
            new JButton("Export PDF");

    private final JTextArea logs =
            new JTextArea();

    private final ReportService reportService =
            new ReportService();
    private ProcessingStats stats;
    /*
      Temporary demo data.
      Later we will pass the real ProcessingStats
      from Dashboard/File Processing.
    */

    public ReportsPanel() {

        setLayout(new BorderLayout(20,20));

        setBorder(BorderFactory.createEmptyBorder(
                20,20,20,20));

        JLabel title =
                new JLabel(
                        "Reports",
                        SwingConstants.CENTER);

        title.setFont(
                new Font(
                        "Segoe UI",
                        Font.BOLD,
                        28));

        add(title,BorderLayout.NORTH);

        JPanel buttons =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.CENTER,
                                20,
                                10));

        buttons.add(txtButton);
        buttons.add(csvButton);
        buttons.add(pdfButton);

        add(buttons,BorderLayout.CENTER);

        logs.setEditable(false);

        add(new JScrollPane(logs),
                BorderLayout.SOUTH);

        registerEvents();



        EventBus.getInstance().register(event -> {

            if (event.type() == EventType.PROCESSING_COMPLETED) {

                stats = (ProcessingStats) event.data();

            }

        });
    }

    /*
        Called after processing is completed.
    */


    private void registerEvents(){

        txtButton.addActionListener(e ->
                export("txt"));

        csvButton.addActionListener(e ->
                export("csv"));

        pdfButton.addActionListener(e ->
                export("pdf"));

    }

    private void export(String type){

        if (stats == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please process files first.");

            return;

        }

        JFileChooser chooser =
                new JFileChooser();



        chooser.setSelectedFile(
                new File(
                        "ProcessingReport."+type));

        if(chooser.showSaveDialog(this)
                != JFileChooser.APPROVE_OPTION){

            return;

        }

        try{

            switch(type){

                case "txt" ->
                        reportService.exportTXT(

                                chooser.getSelectedFile()
                                        .toPath(),

                                stats);

                case "csv" ->
                        reportService.exportCSV(

                                chooser.getSelectedFile()
                                        .toPath(),

                                stats);

                case "pdf" ->
                        reportService.exportPDF(

                                chooser.getSelectedFile()
                                        .toPath(),

                                stats);

            }

            logs.append(
                    type.toUpperCase()
                            +" Report Exported Successfully\n");

            JOptionPane.showMessageDialog(

                    this,

                    "Report Exported Successfully"

            );

        }

        catch(Exception ex){

            JOptionPane.showMessageDialog(

                    this,

                    ex.getMessage(),

                    "Error",

                    JOptionPane.ERROR_MESSAGE

            );

        }

    }

}