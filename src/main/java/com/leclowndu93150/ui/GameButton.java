package com.leclowndu93150.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;

public class GameButton extends JButton {
    private boolean hovered = false;
    private boolean pressed = false;
    private Color baseColor;
    private Color hoverColor;
    private Color pressColor;
    private int arc = 12;
    private String tooltipDesc;

    public GameButton(String text) {
        this(text, Theme.ACCENT, Theme.ACCENT_HOVER, Theme.ACCENT_DARK);
    }

    public GameButton(String text, Color base, Color hover, Color press) {
        super(text);
        this.baseColor = base;
        this.hoverColor = hover;
        this.pressColor = press;

        setContentAreaFilled(false);
        setBorderPainted(false);
        setFocusPainted(false);
        setFont(Theme.BUTTON);
        setForeground(Theme.TEXT);
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        setToolTipText(text);

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                hovered = true;
                repaint();
            }

            @Override
            public void mouseExited(MouseEvent e) {
                hovered = false;
                pressed = false;
                repaint();
            }

            @Override
            public void mousePressed(MouseEvent e) {
                pressed = true;
                repaint();
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                pressed = false;
                repaint();
            }
        });
    }

    public void setColors(Color base, Color hover, Color press) {
        this.baseColor = base;
        this.hoverColor = hover;
        this.pressColor = press;
        repaint();
    }

    public void setTooltipDescription(String desc) {
        this.tooltipDesc = desc;
    }

    @Override
    public JToolTip createToolTip() {
        GameTooltip tip = new GameTooltip();
        tip.setComponent(this);
        tip.setContent(getText(), tooltipDesc);
        return tip;
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int w = getWidth();
        int h = getHeight();

        Color bgColor = pressed ? pressColor : (hovered ? hoverColor : baseColor);

        g2.setColor(new Color(0, 0, 0, 50));
        g2.fill(new RoundRectangle2D.Float(2, 4, w - 4, h - 4, arc, arc));

        g2.setColor(bgColor);
        g2.fill(new RoundRectangle2D.Float(0, 0, w - 2, h - 4, arc, arc));

        if (hovered && !pressed) {
            g2.setColor(new Color(255, 255, 255, 30));
            g2.fill(new RoundRectangle2D.Float(0, 0, w - 2, (h - 4) / 2f, arc, arc));
        }

        g2.setColor(getForeground());
        g2.setFont(getFont());
        FontMetrics fm = g2.getFontMetrics();
        int textX = (w - fm.stringWidth(getText())) / 2;
        int textY = (h - 4 + fm.getAscent() - fm.getDescent()) / 2;
        g2.drawString(getText(), textX, textY);

        g2.dispose();
    }

    @Override
    public Dimension getPreferredSize() {
        FontMetrics fm = getFontMetrics(getFont());
        int w = fm.stringWidth(getText()) + Theme.scaled(40);
        int h = fm.getHeight() + Theme.scaled(20);
        return new Dimension(Math.max(Theme.scaled(120), w), Math.max(Theme.scaled(40), h));
    }
}
