package com.leclowndu93150.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class GameTooltip extends JToolTip {
    private static final Color BG_COLOR = new Color(16, 0, 16, 240);
    private static final Color BORDER_OUTER = new Color(80, 0, 128);
    private static final Color BORDER_INNER = new Color(40, 0, 80);
    private static final Color TEXT_COLOR = new Color(255, 255, 255);
    private static final Color TEXT_SECONDARY = new Color(170, 170, 170);

    private String title;
    private String description;

    public GameTooltip() {
        setOpaque(false);
        setBackground(new Color(0, 0, 0, 0));
        setBorder(BorderFactory.createEmptyBorder(
                Theme.scaled(8), Theme.scaled(10), Theme.scaled(8), Theme.scaled(10)));
        setFont(Theme.SMALL);
    }

    public void setContent(String title, String description) {
        this.title = title;
        this.description = description;
        setTipText(title);
    }

    @Override
    public void setTipText(String tipText) {
        super.setTipText(tipText);
        if (title == null) {
            title = tipText;
        }
    }

    @Override
    public Dimension getPreferredSize() {
        Font scaledFont = Theme.SMALL;
        FontMetrics fmTitle = getFontMetrics(scaledFont.deriveFont(Font.BOLD));
        FontMetrics fmDesc = getFontMetrics(scaledFont);

        int width = fmTitle.stringWidth(title != null ? title : getTipText()) + Theme.scaled(24);
        int height = fmTitle.getHeight() + Theme.scaled(16);

        if (description != null && !description.isEmpty()) {
            for (String line : description.split("\n")) {
                width = Math.max(width, fmDesc.stringWidth(line) + Theme.scaled(24));
                height += fmDesc.getHeight();
            }
            height += Theme.scaled(4);
        }

        return new Dimension(width, height);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        int w = getWidth();
        int h = getHeight();
        int arc = Theme.scaled(4);

        g2.setColor(BORDER_OUTER);
        g2.fill(new RoundRectangle2D.Float(0, 0, w, h, arc + 2, arc + 2));

        g2.setColor(BORDER_INNER);
        g2.fill(new RoundRectangle2D.Float(1, 1, w - 2, h - 2, arc, arc));

        g2.setColor(BG_COLOR);
        g2.fill(new RoundRectangle2D.Float(2, 2, w - 4, h - 4, arc - 1, arc - 1));

        String displayTitle = title != null ? title : getTipText();
        if (displayTitle == null) displayTitle = "";

        Font scaledFont = Theme.SMALL;
        g2.setFont(scaledFont.deriveFont(Font.BOLD));
        FontMetrics fm = g2.getFontMetrics();
        g2.setColor(TEXT_COLOR);
        g2.drawString(displayTitle, Theme.scaled(10), Theme.scaled(8) + fm.getAscent());

        if (description != null && !description.isEmpty()) {
            g2.setFont(scaledFont);
            fm = g2.getFontMetrics();
            g2.setColor(TEXT_SECONDARY);

            int y = Theme.scaled(8) + g2.getFontMetrics(scaledFont.deriveFont(Font.BOLD)).getHeight() + Theme.scaled(4);
            for (String line : description.split("\n")) {
                g2.drawString(line, Theme.scaled(10), y + fm.getAscent());
                y += fm.getHeight();
            }
        }

        g2.dispose();
    }

    public static void install() {
        ToolTipManager.sharedInstance().setInitialDelay(200);
        ToolTipManager.sharedInstance().setDismissDelay(10000);

        UIManager.put("ToolTip.background", new Color(0, 0, 0, 0));
        UIManager.put("ToolTip.foreground", Color.WHITE);
        UIManager.put("ToolTip.border", BorderFactory.createEmptyBorder());
    }
}
