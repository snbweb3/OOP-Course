package imutabl.ui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.awt.Image;
import java.net.URL;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.UIManager;
import javax.swing.border.Border;

public class Theme {
    public static final Color BACKGROUND = new Color(5, 5, 5);
    public static final Color SURFACE = new Color(14, 17, 22);
    public static final Color RAISED = new Color(22, 27, 34);
    public static final Color STRONG = new Color(30, 38, 48);
    public static final Color OVERLAY = new Color(42, 51, 64);
    public static final Color BORDER = new Color(28, 32, 38);
    public static final Color ORANGE = new Color(247, 147, 26);
    public static final Color HOVER = new Color(237, 106, 31);
    public static final Color BLUE = new Color(17, 145, 231);
    public static final Color CYAN = new Color(87, 217, 255);
    public static final Color TEXT = new Color(255, 255, 255);
    public static final Color SECONDARY = new Color(184, 192, 204);
    public static final Color MUTED = new Color(125, 135, 148);
    public static final Color SUCCESS = new Color(34, 197, 94);
    public static final Color ERROR = new Color(239, 68, 68);
    public static final Color SOFT = new Color(40, 28, 14);

    private static String fontName = "";

    public static String getFontName() {
        if (fontName.equalsIgnoreCase("")) {
            String[] wanted = {"Inter", "Segoe UI", "Helvetica Neue", "Arial"};
            String[] names = GraphicsEnvironment.getLocalGraphicsEnvironment().getAvailableFontFamilyNames();
            fontName = "SansSerif";
            for (int i = 0; i < wanted.length; i++) {
                for (int j = 0; j < names.length; j++) {
                    if (names[j].equalsIgnoreCase(wanted[i])) {
                        fontName = names[j];
                        return fontName;
                    }
                }
            }
        }
        return fontName;
    }

    public static Font font(int style, int size) {
        return new Font(getFontName(), style, size);
    }

    public static JLabel label(String text, int style, int size, Color color) {
        JLabel label = new JLabel(text);
        label.setFont(font(style, size));
        label.setForeground(color);
        return label;
    }

    public static String html(String text, int width) {
        String safe = text.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;").replace("\n", "<br>");
        return "<html><body style='width:" + width + "px'>" + safe + "</body></html>";
    }

    public static Border padding(int top, int left, int bottom, int right) {
        return BorderFactory.createEmptyBorder(top, left, bottom, right);
    }

    public static void styleField(JTextField field) {
        field.setBackground(RAISED);
        field.setForeground(TEXT);
        field.setCaretColor(ORANGE);
        field.setSelectionColor(BLUE);
        field.setFont(font(Font.PLAIN, 14));
        field.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(STRONG, 1), padding(10, 12, 10, 12)));
    }

    public static JTextField field(int columns) {
        JTextField field = new JTextField(columns);
        styleField(field);
        return field;
    }

    public static JPasswordField passwordField(int columns) {
        JPasswordField field = new JPasswordField(columns);
        styleField(field);
        return field;
    }

    public static void fixWidth(JComponent component, int width) {
        Dimension size = component.getPreferredSize();
        component.setPreferredSize(new Dimension(width, size.height));
        component.setMaximumSize(new Dimension(width, size.height));
        component.setAlignmentX(0f);
    }

    public static ImageIcon logo(int size) {
        URL url = Theme.class.getResource("/imutabl/images/logo.png");
        if (url == null) {
            return null;
        }
        ImageIcon icon = new ImageIcon(url);
        Image image = icon.getImage().getScaledInstance(size, size, Image.SCALE_SMOOTH);
        return new ImageIcon(image);
    }

    public static void apply() {
        UIManager.put("swing.boldMetal", Boolean.FALSE);
        UIManager.put("OptionPane.background", SURFACE);
        UIManager.put("Panel.background", SURFACE);
        UIManager.put("OptionPane.messageForeground", TEXT);
        UIManager.put("OptionPane.messageFont", font(Font.PLAIN, 14));
        UIManager.put("OptionPane.buttonFont", font(Font.BOLD, 13));
        UIManager.put("Label.foreground", TEXT);
        UIManager.put("Button.background", ORANGE);
        UIManager.put("Button.foreground", TEXT);
        UIManager.put("Button.select", HOVER);
        UIManager.put("Button.focus", ORANGE);
        UIManager.put("Button.font", font(Font.BOLD, 13));
        UIManager.put("Button.border", BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(ORANGE, 1), padding(6, 18, 6, 18)));
        UIManager.put("Button.gradient", null);
        UIManager.put("TextField.background", RAISED);
        UIManager.put("TextField.foreground", TEXT);
        UIManager.put("TextField.caretForeground", ORANGE);
        UIManager.put("TextField.font", font(Font.PLAIN, 14));
        UIManager.put("TextField.border", BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(STRONG, 1), padding(8, 10, 8, 10)));
        UIManager.put("ToolTip.background", RAISED);
        UIManager.put("ToolTip.foreground", TEXT);
    }
}
