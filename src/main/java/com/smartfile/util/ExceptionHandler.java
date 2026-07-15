package com.smartfile.util;

public final class ExceptionHandler {

    private ExceptionHandler() {
    }

    public static void handle(Exception exception) {

        Logger.LOG.error(exception.getMessage(), exception);

    }

}