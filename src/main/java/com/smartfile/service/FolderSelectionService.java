package com.smartfile.service;

import javax.swing.*;
import java.io.File;
import java.nio.file.Path;

public class FolderSelectionService {

    public Path chooseFolder() {

        JFileChooser chooser = new JFileChooser();

        chooser.setFileSelectionMode(
                JFileChooser.DIRECTORIES_ONLY);

        int result = chooser.showOpenDialog(null);

        if(result == JFileChooser.APPROVE_OPTION){

            File folder = chooser.getSelectedFile();

            return folder.toPath();

        }

        return null;

    }

}