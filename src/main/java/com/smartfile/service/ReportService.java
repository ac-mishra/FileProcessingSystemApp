package com.smartfile.service;

import com.smartfile.model.ProcessingStats;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;
import org.apache.pdfbox.pdmodel.font.PDType1Font;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ReportService {

    public void exportTXT(Path path,
                          ProcessingStats stats) throws IOException {

        String report = """
                ===========================================
                SMART FILE PROCESSING REPORT
                ===========================================

                Total Files      : %d
                Processed Files  : %d
                Failed Files     : %d

                Average Time     : %d ms
                Total Time       : %d ms

                ===========================================
                """
                .formatted(
                        stats.getTotalFiles(),
                        stats.getProcessedFiles(),
                        stats.getFailedFiles(),
                        stats.getAverageProcessingTime(),
                        stats.getTotalProcessingTime());

        Files.writeString(path, report);

    }

    public void exportCSV(Path path,
                          ProcessingStats stats) throws IOException {

        String csv = """
                Metric,Value
                Total Files,%d
                Processed Files,%d
                Failed Files,%d
                Average Time,%d
                Total Time,%d
                """
                .formatted(
                        stats.getTotalFiles(),
                        stats.getProcessedFiles(),
                        stats.getFailedFiles(),
                        stats.getAverageProcessingTime(),
                        stats.getTotalProcessingTime());

        Files.writeString(path, csv);

    }

    public void exportPDF(Path path,
                          ProcessingStats stats) throws IOException {

        PDDocument document = new PDDocument();

        PDPage page = new PDPage();

        document.addPage(page);

        PDPageContentStream stream =
                new PDPageContentStream(document, page);

        stream.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA), 14);

        stream.beginText();

        stream.newLineAtOffset(50, 700);

        stream.showText("SMART FILE PROCESSING REPORT");

        stream.newLineAtOffset(0, -30);

        stream.showText("Total Files : " + stats.getTotalFiles());

        stream.newLineAtOffset(0, -20);

        stream.showText("Processed Files : " + stats.getProcessedFiles());

        stream.newLineAtOffset(0, -20);

        stream.showText("Failed Files : " + stats.getFailedFiles());

        stream.newLineAtOffset(0, -20);

        stream.showText("Average Time : " + stats.getAverageProcessingTime() + " ms");

        stream.newLineAtOffset(0, -20);

        stream.showText("Total Time : " + stats.getTotalProcessingTime() + " ms");

        stream.endText();

        stream.close();

        document.save(path.toFile());

        document.close();

    }

}