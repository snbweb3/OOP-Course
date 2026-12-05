package imutabl.ui;

import java.awt.BorderLayout;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import imutabl.exceptions.InvalidActionException;
import imutabl.model.ImutablSystem;
import imutabl.model.User;

public class UserRow extends JPanel implements ActionListener {
    private User user;
    private ImutablSystem system;
    private MainFrame frame;
    private RoundButton followButton;
    private JLabel infoLabel;
    private boolean compact;

    public UserRow(User user, ImutablSystem system, MainFrame frame, boolean compact) {
        super(new BorderLayout(12, 0));
        this.user = user;
        this.system = system;
        this.frame = frame;
        this.compact = compact;
        setOpaque(false);
        setBorder(Theme.padding(8, 0, 8, 0));

        add(new Avatar(user, 40), BorderLayout.WEST);

        JPanel text = new JPanel();
        text.setLayout(new BoxLayout(text, BoxLayout.Y_AXIS));
        text.setOpaque(false);
        JPanel names = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        names.setOpaque(false);
        names.setAlignmentX(0f);
        JLabel nameLabel = Theme.label(user.getDisplayName(), Font.BOLD, 14, Theme.TEXT);
        nameLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        nameLabel.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                openProfile();
            }
        });
        names.add(nameLabel);
        if (user.getBadge().equalsIgnoreCase("Verified")) {
            names.add(Box.createRigidArea(new Dimension(5, 0)));
            names.add(new VerifiedMark(13));
        }
        text.add(names);
        infoLabel = Theme.label("", Font.PLAIN, 12, Theme.MUTED);
        infoLabel.setBorder(Theme.padding(2, 0, 0, 0));
        text.add(infoLabel);
        if (!compact) {
            JLabel bio = Theme.label(user.getBio(), Font.PLAIN, 13, Theme.SECONDARY);
            bio.setBorder(Theme.padding(4, 0, 0, 0));
            text.add(bio);
        }
        add(text, BorderLayout.CENTER);

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 4));
        right.setOpaque(false);
        if (user == system.getCurrentUser()) {
            right.add(Screen.chip("You", Theme.SOFT, Theme.ORANGE));
        } else {
            followButton = RoundButton.primary("Follow");
            followButton.setBorder(Theme.padding(7, 16, 7, 16));
            followButton.addActionListener(this);
            right.add(followButton);
        }
        add(right, BorderLayout.EAST);
        update();
    }

    private void openProfile() {
        frame.showProfile(user);
    }

    private void update() {
        if (compact) {
            infoLabel.setText(user.getHandle());
        } else {
            infoLabel.setText(user.getHandle() + "  .  " + user.getFollowers() + " followers  .  " + user.getRole());
        }
        if (followButton != null) {
            if (system.getCurrentUser().isFollowing(user)) {
                followButton.setText("Following");
                followButton.setFill(Theme.RAISED);
                followButton.setHover(Theme.STRONG);
                followButton.setLine(Theme.STRONG);
            } else {
                followButton.setText("Follow");
                followButton.setFill(Theme.ORANGE);
                followButton.setHover(Theme.HOVER);
                followButton.setLine(null);
            }
        }
    }

    public void actionPerformed(ActionEvent e) {
        try {
            system.followUser(user);
        } catch (InvalidActionException ex) {
            JOptionPane.showMessageDialog(frame, ex.getMessage(), "Cannot follow", JOptionPane.ERROR_MESSAGE);
        } finally {
            update();
            frame.updateBadge();
        }
    }
}
