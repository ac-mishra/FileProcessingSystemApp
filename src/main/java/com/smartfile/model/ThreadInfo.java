package com.smartfile.model;

public record ThreadInfo(

        String threadName,

        ThreadStatus status,

        String currentFile,

        long processedFiles,

        long processingTime

) {
}