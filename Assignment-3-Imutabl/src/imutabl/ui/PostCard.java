package imutabl.ui;

import java.awt.BorderLayout;
import java.awt.Color;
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
import imutabl.model.ImagePost;
import imutabl.model.ImutablSystem;
import imutabl.model.Post;
import imutabl.model.Reportable;
import imutabl.model.User;

public class PostCard extends RoundPanel implements ActionListener {
    private Post post;
    private ImutablSystem system;
    private MainFrame frame;
    private RoundButton likeButton;
    private RoundButton shareButton;
    private RoundButton tipButton;
    private RoundButton reportButton;
    private JPanel chips;

    public PostCard(Post post, ImutablSystem system, MainFrame frame) {
        super(new BorderLayout(14, 0), Theme.SURFACE, Theme.BORDER, 22);
        this.post = post;
        this.system = system;
        this.frame = frame;
        setBorder(Theme.padding(16, 18, 10, 18));

        JPanel left = new JPanel(new BorderLayout());
        left.setOpaque(false);
        left.add(new Avatar(post.getAuthor(), 42), BorderLayout.NORTH);
        add(left, BorderLayout.WEST);

        JPanel body = new JPanel();
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.setOpaque(false);

        JPanel top = new JPanel(new BorderLayout());
        top.setOpaque(false);
        JPanel names = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        names.setOpaque(false);
        JLabel nameLabel = Theme.label(post.getAuthor().getDisplayName(), Font.BOLD, 14, Theme.TEXT);
        nameLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));
        nameLabel.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                openAuthor();
            }
        });
        names.add(nameLabel);
        if (post.getAuthor().getBadge().equalsIgnoreCase("Verified")) {
            names.add(Box.createRigidArea(new Dimension(5, 0)));
            names.add(new VerifiedMark(14));
        }
        JLabel handleLabel = Theme.label(post.getAuthor().getHandle() + "  .  " + post.getTime(), Font.PLAIN, 13, Theme.MUTED);
        handleLabel.setBorder(Theme.padding(0, 6, 0, 0));
        names.add(handleLabel);
        top.add(names, BorderLayout.WEST);
        chips = new JPanel(new FlowLayout(FlowLayout.RIGHT, 6, 0));
        chips.setOpaque(false);
        top.add(chips, BorderLayout.EAST);
        top.setAlignmentX(0f);
        body.add(top);
        body.add(Box.createRigidArea(new Dimension(0, 6)));

        JLabel text = Theme.label(Theme.html(post.getText(), 470), Font.PLAIN, 15, Theme.SECONDARY);
        text.setAlignmentX(0f);
        body.add(text);

        if (post instanceof ImagePost) {
            ImagePost imagePost = (ImagePost) post;
            body.add(Box.createRigidArea(new Dimension(0, 12)));
            body.add(new ImageBox(imagePost.getImageName(), 526, 230));
        }

        body.add(Box.createRigidArea(new Dimension(0, 8)));
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        actions.setOpaque(false);
        actions.setAlignmentX(0f);
        likeButton = RoundButton.ghost("Like");
        shareButton = RoundButton.ghost("Share");
        tipButton = RoundButton.ghost("Tip ETH");
        reportButton = RoundButton.ghost("Report");
        likeButton.addActionListener(this);
        shareButton.addActionListener(this);
        tipButton.addActionListener(this);
        reportButton.addActionListener(this);
        actions.add(likeButton);
        actions.add(shareButton);
        actions.add(tipButton);
        actions.add(reportButton);
        actions.setBorder(Theme.padding(0, 0, 0, 0));
        body.add(actions);

        add(body, BorderLayout.CENTER);
        update();
    }

    private void openAuthor() {
        if (post.getAuthor() instanceof User) {
            frame.showProfile((User) post.getAuthor());
        }
    }

    private void update() {
        if (post.isLiked()) {
            likeButton.setText("Liked  " + post.getLikes());
            likeButton.setForeground(Theme.ORANGE);
        } else {
            likeButton.setText("Like  " + post.getLikes());
            likeButton.setForeground(Theme.MUTED);
        }
        shareButton.setText("Share  " + post.getShares());
        if (post.getReports() > 0) {
            reportButton.setText("Report  " + post.getReports() + "/" + Reportable.MAX_REPORTS);
        } else {
            reportButton.setText("Report");
        }
        tipButton.setVisible(post.getAuthor() != system.getCurrentUser());
        chips.removeAll();
        if (post.isUnderReview()) {
            chips.add(Screen.chip("Under review", new Color(60, 20, 20), Theme.ERROR));
        }
        if (post instanceof ImagePost) {
            chips.add(Screen.chip("1/1 Image", Theme.SOFT, Theme.ORANGE));
        } else {
            chips.add(Screen.chip("Text", Theme.RAISED, Theme.MUTED));
        }
        chips.revalidate();
        revalidate();
        repaint();
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == likeButton) {
            system.likePost(post);
        } else if (e.getSource() == shareButton) {
            system.sharePost(post);
        } else if (e.getSource() == tipButton) {
            frame.openTip(post.getAuthor().getUsername());
        } else if (e.getSource() == reportButton) {
            String reason = JOptionPane.showInputDialog(frame, "Why are you reporting this post?", "Report post", JOptionPane.QUESTION_MESSAGE);
            if (reason != null) {
                try {
                    system.reportPost(post, reason);
                    JOptionPane.showMessageDialog(frame, "Report sent. This post has " + post.getReports() + " of " + Reportable.MAX_REPORTS + " reports.", "Report post", JOptionPane.INFORMATION_MESSAGE);
                } catch (InvalidActionException ex) {
                    JOptionPane.showMessageDialog(frame, ex.getMessage(), "Cannot report", JOptionPane.ERROR_MESSAGE);
                } finally {
                    frame.updateBadge();
                }
            }
        }
        update();
    }
}
