package imutabl.ui;

import java.awt.Cursor;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.JButton;
import javax.swing.SwingConstants;

public class NavButton extends JButton {
    private boolean active;
    private int badge;

    public NavButton() {
        this("Menu");
    }

    public NavButton(String text) {
        super(text);
        active = false;
        badge = 0;
        setHorizontalAlignment(SwingConstants.LEFT);
        setFont(Theme.font(Font.PLAIN, 15));
        setForeground(Theme.SECONDARY);
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setOpaque(false);
        setBorder(Theme.padding(11, 22, 11, 16));
        setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
        if (active) {
            setForeground(Theme.ORANGE);
            setFont(Theme.font(Font.BOLD, 15));
        } else {
            setForeground(Theme.SECONDARY);
            setFont(Theme.font(Font.PLAIN, 15));
        }
        repaint();
    }

    public void setBadge(int badge) {
        this.badge = badge;
        repaint();
    }

    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        if (active) {
            g2.setColor(Theme.RAISED);
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 16, 16);
            g2.setColor(Theme.ORANGE);
            g2.fillRoundRect(0, getHeight() / 2 - 10, 3, 20, 3, 3);
        } else if (getModel().isRollover()) {
            g2.setColor(Theme.SURFACE.brighter());
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 16, 16);
        }
        if (badge > 0) {
            String text = "" + badge;
            g2.setFont(Theme.font(Font.BOLD, 11));
            FontMetrics metrics = g2.getFontMetrics();
            int w = metrics.stringWidth(text) + 12;
            int h = 18;
            int x = getWidth() - w - 12;
            int y = (getHeight() - h) / 2;
            g2.setColor(Theme.ORANGE);
            g2.fillRoundRect(x, y, w, h, h, h);
            g2.setColor(Theme.TEXT);
            g2.drawString(text, x + 6, y + (h - metrics.getHeight()) / 2 + metrics.getAscent());
        }
        g2.dispose();
        super.paintComponent(g);
    }
}
