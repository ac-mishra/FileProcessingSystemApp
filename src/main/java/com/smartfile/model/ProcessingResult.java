package com.smartfile.model;

public record ProcessingResult(

        String fileName,

        boolean success,

        long processingTime,

        long lineCount,

        long wordCount,

        long characterCount,

        String threadName,

        String errorMessage

) {
}