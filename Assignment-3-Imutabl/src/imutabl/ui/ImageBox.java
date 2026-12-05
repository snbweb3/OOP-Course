package imutabl.ui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.RoundRectangle2D;

import javax.swing.JComponent;

public class ImageBox extends JComponent {
    private String imageName;

    public ImageBox() {
        this("Image", 500, 240);
    }

    public ImageBox(String imageName, int width, int height) {
        this.imageName = imageName;
        setPreferredSize(new Dimension(width, height));
        setMaximumSize(new Dimension(width, height));
        setAlignmentX(0f);
    }

    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        int w = getWidth();
        int h = getHeight();
        Color first = Theme.ORANGE;
        Color second = Theme.BLUE;
        int total = 0;
        for (int i = 0; i < imageName.length(); i++) {
            total = total + imageName.charAt(i);
        }
        if (total % 3 == 1) {
            first = new Color(139, 92, 246);
            second = Theme.CYAN;
        } else if (total % 3 == 2) {
            first = new Color(236, 72, 153);
            second = Theme.ORANGE;
        }
        g2.setClip(new RoundRectangle2D.Float(0, 0, w, h, 18, 18));
        g2.setPaint(new GradientPaint(0, 0, first.darker(), w, h, second.darker().darker()));
        g2.fillRect(0, 0, w, h);
        g2.setColor(new Color(255, 255, 255, 30));
        g2.fillOval(w - h / 2 - 40, -h / 4, h, h);
        g2.setColor(new Color(0, 0, 0, 60));
        int[] xs = {0, w / 3, w / 2, w * 3 / 4, w, w, 0};
        int[] ys = {h * 3 / 4, h / 2, h * 2 / 3, h * 2 / 5, h * 3 / 5, h, h};
        g2.fillPolygon(xs, ys, 7);
        g2.setColor(new Color(0, 0, 0, 120));
        g2.fillRoundRect(12, h - 40, g2.getFontMetrics(Theme.font(Font.BOLD, 12)).stringWidth(imageName) + 24, 28, 14, 14);
        g2.setColor(Color.WHITE);
        g2.setFont(Theme.font(Font.BOLD, 12));
        g2.drawString(imageName, 24, h - 21);
        g2.dispose();
    }
}
