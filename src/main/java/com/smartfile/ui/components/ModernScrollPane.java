package com.smartfile.ui.components;

import javax.swing.*;

public class ModernScrollPane extends JScrollPane{

    public ModernScrollPane(JComponent component){

        super(component);

        setBorder(null);

        getVerticalScrollBar().setUnitIncrement(16);

        setOpaque(false);

        getViewport().setOpaque(false);

    }

}