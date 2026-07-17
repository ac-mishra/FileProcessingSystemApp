package com.smartfile.service;

import com.smartfile.model.FileInfo;
import com.smartfile.model.ProcessingResult;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

public class FileAnalysisService {

    public ProcessingResult analyze(FileInfo fileInfo) {

        long startTime = System.currentTimeMillis();

        long lineCount = 0;
        long wordCount = 0;
        long characterCount = 0;

        try (BufferedReader reader =
                     Files.newBufferedReader(
                             fileInfo.path(),
                             StandardCharsets.UTF_8)) {

            String line;

            while ((line = reader.readLine()) != null) {

                lineCount++;

                characterCount += line.length();

                String trimmed = line.trim();

                if (!trimmed.isEmpty()) {

                    wordCount += trimmed.split("\\s+").length;

                }

            }

            long endTime = System.currentTimeMillis();

            return new ProcessingResult(

                    fileInfo.fileName(),

                    true,

                    endTime - startTime,

                    lineCount,

                    wordCount,

                    characterCount,

                    Thread.currentThread().getName(),

                    null

            );

        } catch (IOException ex) {

            return new ProcessingResult(

                    fileInfo.fileName(),

                    false,

                    0,

                    0,

                    0,

                    0,

                    Thread.currentThread().getName(),

                    ex.getMessage()

            );

        }

    }

}