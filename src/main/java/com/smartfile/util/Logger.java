package com.smartfile.util;

import org.apache.logging.log4j.LogManager;

public final class Logger {

    private Logger() {
    }

    public static final org.apache.logging.log4j.Logger LOG =
            LogManager.getLogger("SmartFile");


}