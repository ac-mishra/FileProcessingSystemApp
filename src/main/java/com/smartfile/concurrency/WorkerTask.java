package com.smartfile.concurrency;

import com.smartfile.model.FileInfo;
import com.smartfile.model.ProcessingResult;
import com.smartfile.service.FileAnalysisService;

import java.util.concurrent.Callable;

public class WorkerTask implements Callable<ProcessingResult> {

    private final FileInfo fileInfo;
    private final FileAnalysisService analysisService;

    public WorkerTask(FileInfo fileInfo,
                      FileAnalysisService analysisService) {

        this.fileInfo = fileInfo;
        this.analysisService = analysisService;
    }

    @Override
    public ProcessingResult call() {

        return analysisService.analyze(fileInfo);

    }

}