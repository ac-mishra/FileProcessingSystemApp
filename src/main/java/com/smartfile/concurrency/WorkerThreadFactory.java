package com.smartfile.concurrency;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public class WorkerThreadFactory implements ThreadFactory {

    private final AtomicInteger threadCounter = new AtomicInteger(1);

    @Override
    public Thread newThread(Runnable runnable) {

        Thread thread = new Thread(runnable);

        thread.setName("FileWorker-" + threadCounter.getAndIncrement());

        thread.setDaemon(false);

        thread.setUncaughtExceptionHandler((t, ex) -> {
            System.err.println(
                    "Unhandled exception in " +
                            t.getName() +
                            ": " +
                            ex.getMessage());
        });

        return thread;
    }
}