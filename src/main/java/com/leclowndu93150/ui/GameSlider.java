package com.leclowndu93150.ui;

import javax.swing.*;
import javax.swing.plaf.basic.BasicSliderUI;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class GameSlider extends JSlider {
    public GameSlider(int min, int max, int value) {
        super(min, max, value);
        setOpaque(false);
        setUI(new GameSliderUI(this));
    }

    private static class GameSliderUI extends BasicSliderUI {
        public GameSliderUI(JSlider slider) {
            super(slider);
        }

        @Override
        public void paintTrack(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int cy = trackRect.y + trackRect.height / 2;
            int trackHeight = Theme.scaled(8);

            g2.setColor(Theme.BG_LIGHT);
            g2.fill(new RoundRectangle2D.Float(trackRect.x, cy - trackHeight / 2f,
                    trackRect.width, trackHeight, trackHeight, trackHeight));

            int fillWidth = thumbRect.x - trackRect.x + thumbRect.width / 2;
            g2.setColor(Theme.ACCENT);
            g2.fill(new RoundRectangle2D.Float(trackRect.x, cy - trackHeight / 2f,
                    fillWidth, trackHeight, trackHeight, trackHeight));

            g2.dispose();
        }

        @Override
        public void paintThumb(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int size = Theme.scaled(18);
            int x = thumbRect.x + (thumbRect.width - size) / 2;
            int y = thumbRect.y + (thumbRect.height - size) / 2;

            g2.setColor(new Color(0, 0, 0, 40));
            g2.fillOval(x + 1, y + 2, size, size);

            g2.setColor(Theme.ACCENT);
            g2.fillOval(x, y, size, size);

            g2.setColor(new Color(255, 255, 255, 60));
            g2.fillOval(x + Theme.scaled(3), y + Theme.scaled(3), size / 2, size / 2);

            g2.dispose();
        }

        @Override
        public void paintFocus(Graphics g) {
        }
    }
}
