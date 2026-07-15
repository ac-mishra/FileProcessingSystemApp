package com.smartfile.constants;

public final class AppConstants {

    private AppConstants() {
    }

    // Application
    public static final String APP_NAME =
            "Smart File Processing & Analytics Suite";

    public static final String VERSION =
            "1.0.0";

    public static final String COMPANY =
            "Developed by Amrit Chandan Mishra";

    // Window
    public static final int WINDOW_WIDTH = 1400;
    public static final int WINDOW_HEIGHT = 850;

    // Thread Pool
    public static final int DEFAULT_THREAD_POOL_SIZE = 4;
    public static final int MAX_THREAD_POOL_SIZE = 16;

    // Supported Extensions
    public static final String[] SUPPORTED_EXTENSIONS = {
            "txt",
            "csv",
            "log",
            "json",
            "xml"
    };

}