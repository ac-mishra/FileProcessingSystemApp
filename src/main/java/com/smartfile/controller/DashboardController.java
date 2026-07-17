package com.smartfile.controller;

import com.smartfile.model.ProcessingStats;
import com.smartfile.service.FileProcessingService;
import com.smartfile.service.FolderSelectionService;

import javax.swing.*;
import java.awt.*;
import java.nio.file.Path;

public class DashboardController {

    private final FolderSelectionService folderService =
            new FolderSelectionService();

    private final FileProcessingService processingService =
            new FileProcessingService();

    public ProcessingStats startProcessing(){

        Path folder =
                folderService.chooseFolder();

        if(folder == null){

            return null;

        }

        return processingService.processFolder(folder);

    }

}