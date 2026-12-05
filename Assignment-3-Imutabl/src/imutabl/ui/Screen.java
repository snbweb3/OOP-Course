package imutabl.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

import imutabl.model.ImutablSystem;

public abstract class Screen extends JPanel {
    public static final int MAIN = 620;
    public static final int SIDE = 300;

    protected ImutablSystem system;
    protected MainFrame frame;
    protected JPanel main;
    protected JPanel side;
    protected JScrollPane scroll;

    public Screen(ImutablSystem system, MainFrame frame, boolean hasSide) {
        super(new BorderLayout());
        this.system = system;
        this.frame = frame;
        setBackground(Theme.BACKGROUND);

        main = new JPanel();
        main.setLayout(new BoxLayout(main, BoxLayout.Y_AXIS));
        main.setOpaque(false);
        main.setAlignmentY(0f);

        side = new JPanel();
        side.setLayout(new BoxLayout(side, BoxLayout.Y_AXIS));
        side.setOpaque(false);
        side.setAlignmentY(0f);

        JPanel row = new JPanel();
        row.setLayout(new BoxLayout(row, BoxLayout.X_AXIS));
        row.setOpaque(false);
        row.add(main);
        if (hasSide) {
            row.add(Box.createRigidArea(new Dimension(24, 0)));
            row.add(side);
        }

        ScrollPage page = new ScrollPage();
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.gridy = 0;
        c.weightx = 1;
        c.weighty = 1;
        c.anchor = GridBagConstraints.NORTH;
        c.insets = new Insets(32, 24, 40, 24);
        page.add(row, c);

        scroll = new JScrollPane(page);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(Theme.BACKGROUND);
        scroll.getVerticalScrollBar().setUI(new DarkScrollBar());
        scroll.getVerticalScrollBar().setPreferredSize(new Dimension(10, 0));
        scroll.getVerticalScrollBar().setUnitIncrement(20);
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        add(scroll, BorderLayout.CENTER);
    }

    public abstract String getTitle();

    public abstract void refresh();

    protected void clear() {
        main.removeAll();
        side.removeAll();
    }

    protected void done() {
        main.revalidate();
        side.revalidate();
        repaint();
        scrollTop();
    }

    protected void scrollTop() {
        scroll.getVerticalScrollBar().setValue(0);
    }

    protected void addMain(JComponent component, int gap) {
        Theme.fixWidth(component, MAIN);
        main.add(component);
        main.add(Box.createRigidArea(new Dimension(0, gap)));
    }

    protected void addSide(JComponent component, int gap) {
        Theme.fixWidth(component, SIDE);
        side.add(component);
        side.add(Box.createRigidArea(new Dimension(0, gap)));
    }

    protected JPanel header(String title, String subtitle) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setOpaque(false);
        JPanel text = new JPanel();
        text.setLayout(new BoxLayout(text, BoxLayout.Y_AXIS));
        text.setOpaque(false);
        text.add(Theme.label(title, Font.BOLD, 28, Theme.TEXT));
        text.add(Box.createRigidArea(new Dimension(0, 4)));
        text.add(Theme.label(subtitle, Font.PLAIN, 14, Theme.MUTED));
        panel.add(text, BorderLayout.WEST);
        panel.setBorder(Theme.padding(0, 4, 4, 4));
        return panel;
    }

    protected JLabel section(String text) {
        JLabel label = Theme.label(text, Font.BOLD, 13, Theme.MUTED);
        label.setBorder(Theme.padding(6, 6, 2, 6));
        return label;
    }

    protected RoundPanel card() {
        RoundPanel panel = new RoundPanel(new BorderLayout(), Theme.SURFACE, Theme.BORDER, 22);
        panel.setBorder(Theme.padding(18, 20, 18, 20));
        return panel;
    }

    protected JPanel flow(int gap) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, gap, 0));
        panel.setOpaque(false);
        return panel;
    }

    protected JPanel stack() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setOpaque(false);
        return panel;
    }

    public static RoundPanel chip(String text, Color fill, Color textColor) {
        RoundPanel chip = new RoundPanel(new FlowLayout(FlowLayout.CENTER, 0, 0), fill, null, 16);
        chip.setBorder(Theme.padding(3, 10, 3, 10));
        chip.add(Theme.label(text, Font.BOLD, 11, textColor));
        chip.setMaximumSize(chip.getPreferredSize());
        return chip;
    }

    protected void showError(String title, String message) {
        JOptionPane.showMessageDialog(frame, message, title, JOptionPane.ERROR_MESSAGE);
    }

    protected void showInfo(String title, String message) {
        JOptionPane.showMessageDialog(frame, message, title, JOptionPane.INFORMATION_MESSAGE);
    }
}
