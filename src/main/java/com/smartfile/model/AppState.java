package com.smartfile.model;

public final class AppState {

    private static ProcessingStats processingStats;

    private AppState() {
    }

    public static ProcessingStats getProcessingStats() {
        return processingStats;
    }

    public static void setProcessingStats(
            ProcessingStats stats) {

        processingStats = stats;

    }

}