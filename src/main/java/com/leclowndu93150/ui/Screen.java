package com.leclowndu93150.ui;

import javax.swing.*;
import java.awt.*;

public abstract class Screen extends JPanel {
    protected ScreenManager manager;

    public Screen() {
        setBackground(Theme.BG_DARK);
        setLayout(new BorderLayout());
    }

    public void setManager(ScreenManager manager) {
        this.manager = manager;
    }

    public abstract void onShow();
    public abstract void onHide();

    public void rebuild() {
    }
}
