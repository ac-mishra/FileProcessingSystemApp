package com.smartfile.config;

import com.formdev.flatlaf.FlatLightLaf;

import javax.swing.*;

public final class ThemeManager {

    private ThemeManager() {
    }

    public static void applyTheme() {

        FlatLightLaf.setup();

        UIManager.put("Button.arc", 16);
        UIManager.put("Component.arc", 16);
        UIManager.put("ProgressBar.arc", 16);
        UIManager.put("TextComponent.arc", 12);
        UIManager.put("ScrollBar.width", 12);
        UIManager.put("Table.showHorizontalLines", false);
        UIManager.put("Table.showVerticalLines", false);

    }

}