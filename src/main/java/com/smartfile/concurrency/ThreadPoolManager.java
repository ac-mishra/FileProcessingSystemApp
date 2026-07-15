package com.smartfile.concurrency;

import java.util.concurrent.ExecutorCompletionService;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ThreadPoolManager {

    private ExecutorService executorService;
    private ExecutorCompletionService<?> completionService;

    public void initialize(int threadCount) {

        shutdown();

        executorService =
                Executors.newFixedThreadPool(
                        threadCount,
                        new WorkerThreadFactory());

        completionService =
                new ExecutorCompletionService<>(executorService);

    }

    public ExecutorService getExecutorService() {
        return executorService;
    }

    @SuppressWarnings("unchecked")
    public <T> ExecutorCompletionService<T> getCompletionService() {
        return (ExecutorCompletionService<T>) completionService;
    }

    public void shutdown() {

        if (executorService != null) {
            executorService.shutdownNow();
        }

    }

}