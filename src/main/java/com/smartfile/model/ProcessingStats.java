package com.smartfile.model;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

public class ProcessingStats {

    private final AtomicInteger totalFiles = new AtomicInteger();
    private final AtomicInteger processedFiles = new AtomicInteger();
    private final AtomicInteger failedFiles = new AtomicInteger();

    private final AtomicLong totalProcessingTime = new AtomicLong();

    public void reset() {
        totalFiles.set(0);
        processedFiles.set(0);
        failedFiles.set(0);
        totalProcessingTime.set(0);
    }

    public void setTotalFiles(int total) {
        totalFiles.set(total);
    }

    public void incrementProcessedFiles() {
        processedFiles.incrementAndGet();
    }

    public void incrementFailedFiles() {
        failedFiles.incrementAndGet();
    }

    public void addProcessingTime(long time) {
        totalProcessingTime.addAndGet(time);
    }

    public void update(ProcessingResult result) {

        if (result.success()) {
            incrementProcessedFiles();
        } else {
            incrementFailedFiles();
        }

        addProcessingTime(result.processingTime());
    }

    public int getTotalFiles() {
        return totalFiles.get();
    }

    public int getProcessedFiles() {
        return processedFiles.get();
    }

    public int getFailedFiles() {
        return failedFiles.get();
    }

    public int getRemainingFiles() {
        return totalFiles.get() - processedFiles.get() - failedFiles.get();
    }

    public int getProgressPercentage() {

        if (totalFiles.get() == 0) {
            return 0;
        }

        return ((processedFiles.get() + failedFiles.get()) * 100)
                / totalFiles.get();
    }

    public long getTotalProcessingTime() {
        return totalProcessingTime.get();
    }

    public long getAverageProcessingTime() {

        int completed = processedFiles.get() + failedFiles.get();

        if (completed == 0) {
            return 0;
        }

        return totalProcessingTime.get() / completed;
    }

    public boolean isCompleted() {
        return getRemainingFiles() == 0;
    }

}