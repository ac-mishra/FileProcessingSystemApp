package com.smartfile.app;

import com.smartfile.util.ExceptionHandler;
import com.smartfile.util.Logger;

public class Main {

    public static void main(String[] args) {

        try {

            Logger.LOG.info("Application Starting");

            AppLauncher.launch();

        }

        catch (Exception ex) {

            ExceptionHandler.handle(ex);

        }

    }

}