package com.smartfile.service;

import com.smartfile.concurrency.ThreadPoolManager;
import com.smartfile.concurrency.WorkerTask;
import com.smartfile.events.EventBus;
import com.smartfile.events.EventType;
import com.smartfile.events.ProcessingEvent;
import com.smartfile.model.FileInfo;
import com.smartfile.model.ProcessingResult;
import com.smartfile.model.ProcessingStats;
import com.smartfile.util.ExceptionHandler;
import com.smartfile.util.FileScanner;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorCompletionService;

public class FileProcessingService {

    private final FileScanner scanner;
    private final ThreadPoolManager threadPoolManager;
    private final FileAnalysisService analysisService;
    private final ProcessingStats stats;

    public FileProcessingService() {

        this.scanner = new FileScanner();
        this.threadPoolManager = new ThreadPoolManager();
        this.analysisService = new FileAnalysisService();
        this.stats = new ProcessingStats();

    }

    public void processFolder(Path folder) {

        stats.reset();

        try {

            List<FileInfo> files = scanner.scan(folder);

            stats.setTotalFiles(files.size());

            EventBus.getInstance().publish(
                    new ProcessingEvent(
                            EventType.PROCESSING_STARTED,
                            files.size()
                    )
            );

            int threadCount = Math.max(
                    2,
                    Runtime.getRuntime().availableProcessors()
            );

            threadPoolManager.initialize(threadCount);

            ExecutorCompletionService<ProcessingResult> completionService =
                    threadPoolManager.getCompletionService();

            for (FileInfo file : files) {

                completionService.submit(
                        new WorkerTask(
                                file,
                                analysisService
                        )
                );

            }

            for (int i = 0; i < files.size(); i++) {

                ProcessingResult result =
                        completionService.take().get();

                stats.update(result);

                EventBus.getInstance().publish(
                        new ProcessingEvent(
                                result.success()
                                        ? EventType.FILE_PROCESSED
                                        : EventType.FILE_FAILED,
                                result
                        )
                );

            }

            EventBus.getInstance().publish(
                    new ProcessingEvent(
                            EventType.PROCESSING_COMPLETED,
                            stats
                    )
            );

        }
        catch (IOException |
               InterruptedException |
               ExecutionException ex) {

            ExceptionHandler.handle(ex);

            if (ex instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }

        }
        finally {

            threadPoolManager.shutdown();

        }

    }

    public ProcessingStats getStats() {

        return stats;

    }

}