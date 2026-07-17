package com.smartfile.service;

import com.smartfile.concurrency.ThreadPoolManager;
import com.smartfile.concurrency.WorkerTask;
import com.smartfile.model.FileInfo;
import com.smartfile.model.ProcessingResult;
import com.smartfile.model.ProcessingStats;
import com.smartfile.util.ExceptionHandler;
import com.smartfile.util.FileScanner;
import com.smartfile.events.EventBus;
import com.smartfile.events.EventType;
import com.smartfile.events.ProcessingEvent;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorCompletionService;

public class FileProcessingService {

    private final FileScanner scanner =
            new FileScanner();

    private final ThreadPoolManager threadPoolManager =
            new ThreadPoolManager();

    private final FileAnalysisService analysisService =
            new FileAnalysisService();

    private final ProcessingStats stats =
            new ProcessingStats();

    public ProcessingStats processFolder(Path folder) {

        stats.reset();

        try {

            List<FileInfo> files =
                    scanner.scan(folder);

            stats.setTotalFiles(files.size());

            int threads =
                    Math.max(
                            2,
                            Runtime.getRuntime().availableProcessors()
                    );

            threadPoolManager.initialize(threads);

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
                                EventType.PROGRESS_UPDATED,
                                stats
                        ));

            }

        } catch (IOException |
                 InterruptedException |
                 ExecutionException ex) {

            ExceptionHandler.handle(ex);

            if (ex instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }

        } finally {

            threadPoolManager.shutdown();

        }

        return stats;

    }

}