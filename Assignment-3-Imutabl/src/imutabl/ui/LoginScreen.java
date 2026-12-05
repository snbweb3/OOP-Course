package imutabl.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.RadialGradientPaint;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import imutabl.exceptions.LoginFailedException;
import imutabl.model.ImutablSystem;

public class LoginScreen extends JPanel implements ActionListener {
    private ImutablSystem system;
    private MainFrame frame;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private RoundButton signInButton;

    public LoginScreen(ImutablSystem system, MainFrame frame) {
        super(new GridLayout(1, 2));
        this.system = system;
        this.frame = frame;
        setBackground(Theme.BACKGROUND);

        JPanel brand = new JPanel(new GridBagLayout()) {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                float[] stops = {0f, 1f};
                Color[] orange = {new Color(247, 147, 26, 90), new Color(247, 147, 26, 0)};
                Color[] blue = {new Color(17, 145, 231, 90), new Color(17, 145, 231, 0)};
                g2.setPaint(new RadialGradientPaint(getWidth() * 0.25f, getHeight() * 0.3f, 320, stops, orange));
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.setPaint(new RadialGradientPaint(getWidth() * 0.8f, getHeight() * 0.8f, 360, stops, blue));
                g2.fillRect(0, 0, getWidth(), getHeight());
                g2.dispose();
            }
        };
        brand.setBackground(Theme.SURFACE);
        JPanel brandText = new JPanel();
        brandText.setLayout(new BoxLayout(brandText, BoxLayout.Y_AXIS));
        brandText.setOpaque(false);
        brandText.add(new JLabel(Theme.logo(110)));
        brandText.add(Box.createRigidArea(new Dimension(0, 22)));
        brandText.add(Theme.label("Imutabl", Font.BOLD, 46, Theme.TEXT));
        brandText.add(Box.createRigidArea(new Dimension(0, 6)));
        brandText.add(Theme.label("Post, collect, keep.", Font.PLAIN, 20, Theme.ORANGE));
        brandText.add(Box.createRigidArea(new Dimension(0, 28)));
        brandText.add(Theme.label("Your posts, your pieces.", Font.PLAIN, 15, Theme.SECONDARY));
        brandText.add(Box.createRigidArea(new Dimension(0, 8)));
        brandText.add(Theme.label("Every account comes with a built-in wallet on Base.", Font.PLAIN, 15, Theme.SECONDARY));
        brandText.add(Box.createRigidArea(new Dimension(0, 8)));
        brandText.add(Theme.label("Tip creators in ETH from your built-in wallet.", Font.PLAIN, 15, Theme.SECONDARY));
        brand.add(brandText);
        add(brand);

        JPanel right = new JPanel(new GridBagLayout());
        right.setBackground(Theme.BACKGROUND);
        RoundPanel card = new RoundPanel(new BorderLayout(), Theme.SURFACE, Theme.BORDER, 26);
        card.setBorder(Theme.padding(34, 34, 30, 34));
        JPanel form = new JPanel();
        form.setLayout(new BoxLayout(form, BoxLayout.Y_AXIS));
        form.setOpaque(false);
        form.add(Theme.label("Sign in", Font.BOLD, 28, Theme.TEXT));
        form.add(Box.createRigidArea(new Dimension(0, 6)));
        form.add(Theme.label("Welcome back to Imutabl", Font.PLAIN, 14, Theme.MUTED));
        form.add(Box.createRigidArea(new Dimension(0, 26)));
        form.add(Theme.label("Username", Font.BOLD, 13, Theme.SECONDARY));
        form.add(Box.createRigidArea(new Dimension(0, 8)));
        usernameField = Theme.field(20);
        form.add(usernameField);
        form.add(Box.createRigidArea(new Dimension(0, 16)));
        form.add(Theme.label("Password", Font.BOLD, 13, Theme.SECONDARY));
        form.add(Box.createRigidArea(new Dimension(0, 8)));
        passwordField = Theme.passwordField(20);
        passwordField.addActionListener(this);
        usernameField.addActionListener(this);
        form.add(passwordField);
        form.add(Box.createRigidArea(new Dimension(0, 24)));
        signInButton = RoundButton.primary("Sign in");
        signInButton.setFont(Theme.font(Font.BOLD, 15));
        signInButton.setBorder(Theme.padding(12, 20, 12, 20));
        signInButton.addActionListener(this);
        form.add(signInButton);
        form.add(Box.createRigidArea(new Dimension(0, 24)));

        RoundPanel demo = new RoundPanel(new BorderLayout(), Theme.RAISED, null, 16);
        demo.setBorder(Theme.padding(12, 14, 12, 14));
        JPanel demoText = new JPanel();
        demoText.setLayout(new BoxLayout(demoText, BoxLayout.Y_AXIS));
        demoText.setOpaque(false);
        demoText.add(Theme.label("Demo accounts", Font.BOLD, 12, Theme.ORANGE));
        demoText.add(Box.createRigidArea(new Dimension(0, 6)));
        demoText.add(Theme.label("snbpunks  /  imutabl123", Font.PLAIN, 13, Theme.SECONDARY));
        demoText.add(Box.createRigidArea(new Dimension(0, 3)));
        demoText.add(Theme.label("meesum  /  meesum123", Font.PLAIN, 13, Theme.SECONDARY));
        demo.add(demoText, BorderLayout.CENTER);
        form.add(demo);

        for (int i = 0; i < form.getComponentCount(); i++) {
            ((JComponent) form.getComponent(i)).setAlignmentX(0f);
        }
        Theme.fixWidth(usernameField, 330);
        Theme.fixWidth(passwordField, 330);
        Theme.fixWidth(signInButton, 330);
        Theme.fixWidth(demo, 330);
        card.add(form, BorderLayout.CENTER);
        right.add(card);
        add(right);
    }

    public void reset() {
        usernameField.setText("");
        passwordField.setText("");
    }

    public void actionPerformed(ActionEvent e) {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());
        try {
            system.login(username, password);
            frame.openApp();
        } catch (LoginFailedException ex) {
            JOptionPane.showMessageDialog(frame, ex.getMessage(), "Sign in failed", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(frame, ex.getMessage(), "Missing details", JOptionPane.WARNING_MESSAGE);
        } finally {
            passwordField.setText("");
        }
    }
}
