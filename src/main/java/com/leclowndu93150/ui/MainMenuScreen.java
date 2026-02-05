package com.leclowndu93150.ui;

import javax.swing.*;
import java.awt.*;

public class MainMenuScreen extends Screen {
    private float particleTime = 0;

    public MainMenuScreen() {
        setLayout(new GridBagLayout());
        buildUI();

        Timer timer = new Timer(16, e -> {
            particleTime += 0.016f;
            repaint();
        });
        timer.start();
    }

    private void buildUI() {
        removeAll();

        JPanel content = new JPanel();
        content.setOpaque(false);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));

        JLabel title = new JLabel("PIXEL PHYSICS");
        title.setFont(Theme.TITLE);
        title.setForeground(Theme.ACCENT);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("SANDBOX");
        subtitle.setFont(Theme.HEADING);
        subtitle.setForeground(Theme.TEXT_DIM);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        GameButton playBtn = new GameButton("PLAY");
        playBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        playBtn.addActionListener(e -> manager.showScreen("game"));

        GameButton settingsBtn = new GameButton("SETTINGS");
        settingsBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        settingsBtn.setColors(Theme.BG_LIGHT, new Color(70, 70, 90), Theme.BG_MEDIUM);
        settingsBtn.addActionListener(e -> manager.showScreen("settings"));

        GameButton quitBtn = new GameButton("QUIT");
        quitBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        quitBtn.setColors(new Color(180, 60, 60), new Color(200, 80, 80), new Color(140, 40, 40));
        quitBtn.addActionListener(e -> System.exit(0));

        content.add(title);
        content.add(Box.createVerticalStrut(Theme.scaled(5)));
        content.add(subtitle);
        content.add(Box.createVerticalStrut(Theme.scaled(60)));
        content.add(playBtn);
        content.add(Box.createVerticalStrut(Theme.scaled(15)));
        content.add(settingsBtn);
        content.add(Box.createVerticalStrut(Theme.scaled(15)));
        content.add(quitBtn);

        add(content);
        revalidate();
        repaint();
    }

    @Override
    public void rebuild() {
        buildUI();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int w = getWidth();
        int h = getHeight();

        for (int i = 0; i < 50; i++) {
            float seed = i * 137.5f;
            float x = (float) ((seed * 7.3 + particleTime * 20 * (0.5 + (i % 3) * 0.3)) % w);
            float y = (float) ((seed * 13.7 + particleTime * 30 * (0.3 + (i % 5) * 0.2)) % h);
            float size = 2 + (i % 4);

            int alpha = 30 + (i % 40);
            if (i % 3 == 0) {
                g2.setColor(new Color(255, 107, 53, alpha));
            } else if (i % 3 == 1) {
                g2.setColor(new Color(230, 200, 110, alpha));
            } else {
                g2.setColor(new Color(100, 100, 120, alpha));
            }
            g2.fillOval((int) x, (int) y, (int) size, (int) size);
        }

        g2.dispose();
    }

    @Override
    public void onShow() {
    }

    @Override
    public void onHide() {
    }
}
