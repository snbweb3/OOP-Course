package imutabl.ui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;

import imutabl.model.ImutablSystem;
import imutabl.model.User;

public class Sidebar extends JPanel implements ActionListener {
    private ImutablSystem system;
    private MainFrame frame;
    private String[] names = {"Home", "Explore", "Notifications", "Offers", "Wallet", "Profile"};
    private NavButton[] buttons = new NavButton[6];
    private RoundButton composeButton;
    private RoundButton signOutButton;
    private JPanel userPanel;

    public Sidebar(ImutablSystem system, MainFrame frame) {
        super(new BorderLayout());
        this.system = system;
        this.frame = frame;
        setBackground(Theme.SURFACE);
        setPreferredSize(new Dimension(240, 0));
        setBorder(BorderFactory.createCompoundBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, Theme.BORDER), Theme.padding(26, 16, 20, 16)));

        JPanel top = new JPanel();
        top.setLayout(new BoxLayout(top, BoxLayout.Y_AXIS));
        top.setOpaque(false);

        JPanel brand = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        brand.setOpaque(false);
        JLabel logo = new JLabel(Theme.logo(36));
        brand.add(logo);
        brand.add(Theme.label("Imutabl", Font.BOLD, 22, Theme.TEXT));
        brand.setAlignmentX(0f);
        brand.setMaximumSize(new Dimension(220, 44));
        top.add(brand);
        top.add(Box.createRigidArea(new Dimension(0, 30)));

        for (int i = 0; i < names.length; i++) {
            buttons[i] = new NavButton(names[i]);
            buttons[i].addActionListener(this);
            buttons[i].setAlignmentX(0f);
            buttons[i].setMaximumSize(new Dimension(220, 46));
            top.add(buttons[i]);
            top.add(Box.createRigidArea(new Dimension(0, 4)));
        }
        top.add(Box.createRigidArea(new Dimension(0, 18)));
        composeButton = RoundButton.primary("+  New post");
        composeButton.setFont(Theme.font(Font.BOLD, 15));
        composeButton.setBorder(Theme.padding(12, 20, 12, 20));
        composeButton.addActionListener(this);
        composeButton.setAlignmentX(0f);
        composeButton.setMaximumSize(new Dimension(208, 46));
        top.add(composeButton);
        add(top, BorderLayout.NORTH);

        JPanel bottom = new JPanel();
        bottom.setLayout(new BoxLayout(bottom, BoxLayout.Y_AXIS));
        bottom.setOpaque(false);
        userPanel = new JPanel(new BorderLayout(10, 0));
        userPanel.setOpaque(false);
        userPanel.setAlignmentX(0f);
        bottom.add(userPanel);
        bottom.add(Box.createRigidArea(new Dimension(0, 12)));
        signOutButton = RoundButton.secondary("Sign out");
        signOutButton.addActionListener(this);
        signOutButton.setAlignmentX(0f);
        signOutButton.setMaximumSize(new Dimension(208, 38));
        bottom.add(signOutButton);
        add(bottom, BorderLayout.SOUTH);
    }

    public void updateUser() {
        userPanel.removeAll();
        User user = system.getCurrentUser();
        if (user != null) {
            userPanel.add(new Avatar(user, 38), BorderLayout.WEST);
            JPanel text = new JPanel();
            text.setLayout(new BoxLayout(text, BoxLayout.Y_AXIS));
            text.setOpaque(false);
            text.add(Theme.label(user.getDisplayName(), Font.BOLD, 14, Theme.TEXT));
            text.add(Theme.label(user.getHandle(), Font.PLAIN, 12, Theme.MUTED));
            userPanel.add(text, BorderLayout.CENTER);
        }
        userPanel.revalidate();
        userPanel.repaint();
    }

    public void setActive(String name) {
        for (int i = 0; i < names.length; i++) {
            buttons[i].setActive(names[i].equalsIgnoreCase(name));
        }
    }

    public void setBadge(int count) {
        buttons[2].setBadge(count);
    }

    public void setOffersBadge(int count) {
        buttons[3].setBadge(count);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == composeButton) {
            frame.showScreen("Compose");
        } else if (e.getSource() == signOutButton) {
            frame.logout();
        } else if (e.getSource() == buttons[5]) {
            frame.showProfile(system.getCurrentUser());
        } else {
            for (int i = 0; i < buttons.length; i++) {
                if (e.getSource() == buttons[i]) {
                    frame.showScreen(names[i]);
                }
            }
        }
    }
}
