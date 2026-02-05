package com.leclowndu93150;

import com.formdev.flatlaf.FlatDarkLaf;
import com.leclowndu93150.ui.*;

import javax.swing.*;
import java.awt.*;

public class SandSimulation extends JFrame {
    private final ScreenManager screenManager;

    public SandSimulation() {
        setTitle("Pixel Physics Sandbox");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(800, 600));
        setBackground(Theme.BG_DARK);

        screenManager = new ScreenManager(this);
        screenManager.addScreen("menu", new MainMenuScreen());
        screenManager.addScreen("settings", new SettingsScreen());
        screenManager.addScreen("game", new GameScreen());

        setContentPane(screenManager);
        setSize(900, 700);
        setLocationRelativeTo(null);
    }

    public void start() {
        setVisible(true);
        screenManager.showScreen("menu");
    }

    public static void main(String[] args) {
        try {
            FlatDarkLaf.setup();
            UIManager.put("Button.arc", 10);
            UIManager.put("Component.arc", 10);
            UIManager.put("TextComponent.arc", 10);
        } catch (Exception e) {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
            }
        }

        GameTooltip.install();

        SwingUtilities.invokeLater(() -> {
            SandSimulation sim = new SandSimulation();
            sim.start();
        });
    }
}
