package com.smartfile.util;

import com.smartfile.model.FileInfo;
import com.smartfile.constants.AppConstants;
import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

public class FileScanner {

    public List<FileInfo> scan(Path folder) throws IOException {

        List<FileInfo> files = new ArrayList<>();

        Files.walkFileTree(folder,
                new SimpleFileVisitor<>() {

                    @Override
                    public FileVisitResult visitFile(Path file,
                                                     BasicFileAttributes attrs)
                            throws IOException {

                        String fileName = file.getFileName().toString();

                        int dot = fileName.lastIndexOf('.');

                        if (dot == -1) {
                            return FileVisitResult.CONTINUE;
                        }

                        String extension = fileName.substring(dot + 1).toLowerCase();

                        boolean supported = false;

                        for (String ext : AppConstants.SUPPORTED_EXTENSIONS) {
                            if (ext.equals(extension)) {
                                supported = true;
                                break;
                            }
                        }

                        if (!supported) {
                            return FileVisitResult.CONTINUE;
                        }

                        files.add(new FileInfo(
                                file,
                                fileName,
                                extension,
                                attrs.size(),
                                LocalDateTime.ofInstant(
                                        attrs.lastModifiedTime().toInstant(),
                                        ZoneId.systemDefault()
                                )
                        ));

                        return FileVisitResult.CONTINUE;
                    }


                });

        return files;

    }

}