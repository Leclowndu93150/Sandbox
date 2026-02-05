package com.leclowndu93150.ui;

import javax.swing.*;
import java.awt.*;
import java.util.HashMap;
import java.util.Map;

public class ScreenManager extends JPanel {
    private final CardLayout cardLayout;
    private final Map<String, Screen> screens = new HashMap<>();
    private Screen currentScreen;
    private final JFrame frame;

    public ScreenManager(JFrame frame) {
        this.frame = frame;
        this.cardLayout = new CardLayout();
        setLayout(cardLayout);
        setBackground(Theme.BG_DARK);
    }

    public void addScreen(String name, Screen screen) {
        screen.setManager(this);
        screens.put(name, screen);
        add(screen, name);
    }

    public void showScreen(String name) {
        Screen screen = screens.get(name);
        if (screen == null) return;

        if (currentScreen != null) {
            currentScreen.onHide();
        }

        currentScreen = screen;
        cardLayout.show(this, name);
        currentScreen.onShow();

        frame.revalidate();
        frame.repaint();
    }

    public Screen getScreen(String name) {
        return screens.get(name);
    }

    public JFrame getFrame() {
        return frame;
    }

    public void resizeFrame(int width, int height) {
        frame.setSize(width, height);
        frame.setLocationRelativeTo(null);
    }

    public void rebuildAllScreens() {
        for (Screen screen : screens.values()) {
            screen.rebuild();
        }
        revalidate();
        repaint();
    }
}
