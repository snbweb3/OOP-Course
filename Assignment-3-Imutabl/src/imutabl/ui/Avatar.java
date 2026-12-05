package imutabl.ui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.JComponent;

import imutabl.model.Account;

public class Avatar extends JComponent {
    private Account account;
    private int size;

    public Avatar() {
        this(null, 40);
    }

    public Avatar(Account account, int size) {
        this.account = account;
        this.size = size;
        setPreferredSize(new Dimension(size, size));
        setMinimumSize(new Dimension(size, size));
        setMaximumSize(new Dimension(size, size));
    }

    private String getInitials() {
        if (account == null) {
            return "?";
        }
        String name = account.getDisplayName().trim();
        String initials = name.substring(0, 1);
        int space = name.indexOf(" ");
        if (space > 0 && space < name.length() - 1) {
            initials = initials + name.substring(space + 1, space + 2);
        }
        return initials.toUpperCase();
    }

    private Color getStartColor() {
        Color[] colors = {Theme.ORANGE, Theme.BLUE, new Color(139, 92, 246), new Color(45, 212, 191), new Color(236, 72, 153), Theme.CYAN};
        int index = 0;
        if (account != null) {
            String name = account.getUsername();
            int total = 0;
            for (int i = 0; i < name.length(); i++) {
                total = total + name.charAt(i);
            }
            index = total % colors.length;
        }
        return colors[index];
    }

    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        Color start = getStartColor();
        g2.setPaint(new GradientPaint(0, 0, start, size, size, start.darker().darker()));
        g2.fillOval(0, 0, size - 1, size - 1);
        g2.setColor(new Color(255, 255, 255, 40));
        g2.drawOval(0, 0, size - 1, size - 1);
        g2.setColor(Color.WHITE);
        g2.setFont(Theme.font(Font.BOLD, size * 2 / 5));
        FontMetrics metrics = g2.getFontMetrics();
        String text = getInitials();
        int x = (size - metrics.stringWidth(text)) / 2;
        int y = (size - metrics.getHeight()) / 2 + metrics.getAscent();
        g2.drawString(text, x, y);
        g2.dispose();
    }
}
