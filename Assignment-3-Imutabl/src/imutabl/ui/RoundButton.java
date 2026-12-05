package imutabl.ui;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.JButton;

public class RoundButton extends JButton {
    private Color fill;
    private Color hover;
    private Color line;

    public RoundButton() {
        this("Button", Theme.ORANGE, Theme.HOVER, Theme.TEXT);
    }

    public RoundButton(String text, Color fill, Color hover, Color textColor) {
        super(text);
        this.fill = fill;
        this.hover = hover;
        line = null;
        setForeground(textColor);
        setFont(Theme.font(Font.BOLD, 13));
        setContentAreaFilled(false);
        setFocusPainted(false);
        setBorderPainted(false);
        setOpaque(false);
        setBorder(Theme.padding(9, 18, 9, 18));
        setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public static RoundButton primary(String text) {
        return new RoundButton(text, Theme.ORANGE, Theme.HOVER, Theme.TEXT);
    }

    public static RoundButton secondary(String text) {
        RoundButton button = new RoundButton(text, Theme.RAISED, Theme.STRONG, Theme.TEXT);
        button.setLine(Theme.STRONG);
        return button;
    }

    public static RoundButton ghost(String text) {
        RoundButton button = new RoundButton(text, new Color(0, 0, 0, 0), Theme.RAISED, Theme.MUTED);
        button.setFont(Theme.font(Font.PLAIN, 13));
        button.setBorder(Theme.padding(6, 10, 6, 14));
        return button;
    }

    public void setFill(Color fill) {
        this.fill = fill;
        repaint();
    }

    public void setHover(Color hover) {
        this.hover = hover;
        repaint();
    }

    public void setLine(Color line) {
        this.line = line;
        repaint();
    }

    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        if (getModel().isRollover() || getModel().isPressed()) {
            g2.setColor(hover);
        } else {
            g2.setColor(fill);
        }
        g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, getHeight(), getHeight());
        if (line != null) {
            g2.setColor(line);
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, getHeight(), getHeight());
        }
        g2.dispose();
        super.paintComponent(g);
    }
}
