package com.smartfile.app;

import com.formdev.flatlaf.FlatLightLaf;
import com.smartfile.config.ThemeManager;
import com.smartfile.ui.splash.SplashScreen;

import javax.swing.*;

public final class AppLauncher {

    private AppLauncher() {
    }

    public static void launch() {

        try {

            ThemeManager.applyTheme();

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    null,
                    "Failed to initialize application.\n\n" + ex.getMessage(),
                    "Startup Error",
                    JOptionPane.ERROR_MESSAGE);

            return;
        }

        SwingUtilities.invokeLater(SplashScreen::new);

    }

    private static void configureUI() {

        UIManager.put("Button.arc", 15);
        UIManager.put("Component.arc", 15);
        UIManager.put("ProgressBar.arc", 15);
        UIManager.put("TextComponent.arc", 10);

    }

}