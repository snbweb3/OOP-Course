package imutabl.ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Box;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import imutabl.exceptions.InvalidActionException;
import imutabl.model.ImutablSystem;
import imutabl.model.Post;
import imutabl.model.User;

public class ProfileScreen extends Screen implements ActionListener {
    private User user;
    private RoundButton followButton;
    private RoundButton tipButton;
    private RoundButton reportButton;
    private RoundButton editButton;

    public ProfileScreen(ImutablSystem system, MainFrame frame) {
        super(system, frame, false);
        user = null;
    }

    public String getTitle() {
        return "Profile";
    }

    public void setUser(User user) {
        this.user = user;
    }

    private JPanel stat(String value, String name) {
        JPanel panel = stack();
        panel.add(Theme.label(value, Font.BOLD, 20, Theme.TEXT));
        panel.add(Theme.label(name, Font.PLAIN, 12, Theme.MUTED));
        return panel;
    }

    public void refresh() {
        clear();
        if (user == null) {
            user = system.getCurrentUser();
        }
        RoundPanel profile = new RoundPanel(new BorderLayout(), Theme.SURFACE, Theme.BORDER, 22);
        profile.setBorder(Theme.padding(0, 0, 22, 0));

        JPanel banner = new JPanel(new BorderLayout()) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setPaint(new GradientPaint(0, 0, new Color(150, 92, 22), getWidth(), 0, new Color(12, 92, 150)));
                g2.fillRoundRect(0, 0, getWidth(), 110, 22, 22);
                g2.fillRect(0, 30, getWidth(), 80);
                g2.dispose();
            }
        };
        banner.setOpaque(false);
        banner.setBorder(Theme.padding(64, 24, 12, 24));
        JPanel avatarRing = new RoundPanel(new BorderLayout(), Theme.SURFACE, null, 96);
        avatarRing.setBorder(Theme.padding(4, 4, 4, 4));
        avatarRing.add(new Avatar(user, 88), BorderLayout.CENTER);
        JPanel avatarHolder = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        avatarHolder.setOpaque(false);
        avatarHolder.add(avatarRing);
        banner.add(avatarHolder, BorderLayout.WEST);
        profile.add(banner, BorderLayout.NORTH);

        JPanel info = stack();
        info.setBorder(Theme.padding(0, 24, 0, 24));
        JPanel nameRow = new JPanel(new BorderLayout());
        nameRow.setOpaque(false);
        nameRow.setAlignmentX(0f);
        JPanel names = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        names.setOpaque(false);
        names.add(Theme.label(user.getDisplayName(), Font.BOLD, 24, Theme.TEXT));
        if (user.getBadge().equalsIgnoreCase("Verified")) {
            names.add(Box.createRigidArea(new Dimension(8, 0)));
            names.add(new VerifiedMark(18));
        }
        nameRow.add(names, BorderLayout.WEST);
        JPanel buttons = flow(8);
        if (user == system.getCurrentUser()) {
            editButton = RoundButton.secondary("Edit bio");
            editButton.addActionListener(this);
            buttons.add(editButton);
        } else {
            reportButton = RoundButton.secondary("Report");
            reportButton.addActionListener(this);
            tipButton = RoundButton.secondary("Tip");
            tipButton.addActionListener(this);
            if (system.getCurrentUser().isFollowing(user)) {
                followButton = RoundButton.secondary("Following");
            } else {
                followButton = RoundButton.primary("Follow");
            }
            followButton.addActionListener(this);
            buttons.add(reportButton);
            buttons.add(tipButton);
            buttons.add(followButton);
        }
        nameRow.add(buttons, BorderLayout.EAST);
        info.add(nameRow);
        JPanel handleRow = flow(0);
        handleRow.setAlignmentX(0f);
        handleRow.setBorder(Theme.padding(4, 0, 0, 0));
        handleRow.add(Theme.label(user.getHandle(), Font.PLAIN, 14, Theme.MUTED));
        handleRow.add(Box.createRigidArea(new Dimension(10, 0)));
        handleRow.add(chip(user.getRole(), Theme.SOFT, Theme.ORANGE));
        handleRow.add(Box.createRigidArea(new Dimension(6, 0)));
        if (user.isBlocked()) {
            handleRow.add(chip(user.getStatus(), new Color(60, 20, 20), Theme.ERROR));
        } else {
            handleRow.add(chip(user.getStatus(), new Color(14, 50, 30), Theme.SUCCESS));
        }
        info.add(handleRow);
        info.add(Box.createRigidArea(new Dimension(0, 14)));
        JLabel bio = Theme.label(Theme.html(user.getBio(), 520), Font.PLAIN, 15, Theme.SECONDARY);
        bio.setBorder(Theme.padding(0, 0, 0, 0));
        info.add(bio);
        info.add(Box.createRigidArea(new Dimension(0, 6)));
        JLabel joined = Theme.label(user.getJoined() + "  .  " + user.getWallet().getShortAddress(), Font.PLAIN, 13, Theme.MUTED);
        joined.setBorder(Theme.padding(0, 0, 0, 0));
        info.add(joined);
        info.add(Box.createRigidArea(new Dimension(0, 18)));
        JPanel stats = new JPanel(new GridLayout(1, 4, 10, 0));
        stats.setOpaque(false);
        stats.setAlignmentX(0f);
        stats.setBorder(Theme.padding(0, 0, 0, 0));
        stats.add(stat("" + user.getPostCount(), "Posts"));
        stats.add(stat("" + user.getFollowers(), "Followers"));
        stats.add(stat("" + user.getFollowing(), "Following"));
        stats.add(stat("" + user.getWallet().getBalance(), "ETH"));
        info.add(stats);
        profile.add(info, BorderLayout.CENTER);
        addMain(profile, 20);

        addMain(section("POSTS"), 8);
        Post[] posts = system.getPostsBy(user);
        for (int i = 0; i < posts.length; i++) {
            addMain(new PostCard(posts[i], system, frame), 12);
        }
        if (posts.length == 0) {
            RoundPanel empty = card();
            empty.add(Theme.label("No posts yet", Font.PLAIN, 14, Theme.MUTED), BorderLayout.CENTER);
            addMain(empty, 12);
        }
        Post[] collected = system.getCollectedBy(user);
        if (collected.length > 0) {
            addMain(section("COLLECTED  (" + collected.length + ")"), 8);
            for (int i = 0; i < collected.length; i++) {
                addMain(new PostCard(collected[i], system, frame), 12);
            }
        }
        done();
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == editButton) {
            String bio = (String) JOptionPane.showInputDialog(frame, "Write your new bio", "Edit bio", JOptionPane.PLAIN_MESSAGE, null, null, user.getBio());
            if (bio != null && !bio.trim().equalsIgnoreCase("")) {
                user.setBio(bio.trim());
            }
        } else if (e.getSource() == tipButton) {
            frame.openTip(user.getUsername());
            return;
        } else if (e.getSource() == followButton) {
            try {
                system.followUser(user);
            } catch (InvalidActionException ex) {
                showError("Cannot follow", ex.getMessage());
            } finally {
                frame.updateBadge();
            }
        } else if (e.getSource() == reportButton) {
            String reason = JOptionPane.showInputDialog(frame, "Why are you reporting " + user.getHandle() + "?", "Report account", JOptionPane.QUESTION_MESSAGE);
            if (reason != null) {
                try {
                    user.report(reason);
                    showInfo("Report sent", user.getHandle() + " now has " + user.getReports() + " of " + User.MAX_REPORTS + " reports.");
                } catch (InvalidActionException ex) {
                    showError("Cannot report", ex.getMessage());
                }
            }
        }
        refresh();
    }
}
