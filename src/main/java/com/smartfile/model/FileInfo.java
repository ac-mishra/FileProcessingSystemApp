package com.smartfile.model;

import java.nio.file.Path;
import java.time.LocalDateTime;

public record FileInfo(
        Path path,
        String fileName,
        String extension,
        long size,
        LocalDateTime lastModified
) {
}