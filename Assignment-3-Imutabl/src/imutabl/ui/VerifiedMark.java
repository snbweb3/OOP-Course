package imutabl.ui;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.JComponent;

public class VerifiedMark extends JComponent {
    private int size;

    public VerifiedMark() {
        this(14);
    }

    public VerifiedMark(int size) {
        this.size = size;
        setPreferredSize(new Dimension(size, size));
        setMaximumSize(new Dimension(size, size));
        setToolTipText("Verified");
    }

    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int y = (getHeight() - size) / 2;
        g2.setColor(Theme.BLUE);
        g2.fillOval(0, y, size, size);
        g2.setColor(Color.WHITE);
        g2.setStroke(new BasicStroke(size / 7f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2.drawLine(size * 3 / 10, y + size / 2, size * 9 / 20, y + size * 13 / 20);
        g2.drawLine(size * 9 / 20, y + size * 13 / 20, size * 7 / 10, y + size * 7 / 20);
        g2.dispose();
    }
}
