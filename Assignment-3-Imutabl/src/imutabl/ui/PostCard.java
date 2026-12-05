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

import imutabl.exceptions.InsufficientBalanceException;
import imutabl.exceptions.InvalidActionException;
import imutabl.model.ImagePost;
import imutabl.model.ImutablSystem;
import imutabl.model.Post;
import imutabl.model.Reply;
import imutabl.model.Reportable;
import imutabl.model.User;
import imutabl.model.Wallet;

public class PostCard extends RoundPanel implements ActionListener {
    private Post post;
    private ImutablSystem system;
    private MainFrame frame;
    private RoundButton likeButton;
    private RoundButton shareButton;
    private RoundButton replyButton;
    private RoundButton tipButton;
    private RoundButton reportButton;
    private RoundButton collectButton;
    private RoundButton offerButton;
    private RoundButton sellButton;
    private JLabel tradeLabel;
    private JLabel replyLabel;
    private JPanel tradeRow;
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

        replyLabel = Theme.label("", Font.PLAIN, 13, Theme.MUTED);
        replyLabel.setAlignmentX(0f);
        replyLabel.setBorder(Theme.padding(8, 0, 0, 0));
        body.add(replyLabel);
        tradeLabel = Theme.label("", Font.BOLD, 13, Theme.ORANGE);
        tradeLabel.setAlignmentX(0f);
        tradeLabel.setBorder(Theme.padding(8, 0, 0, 0));
        body.add(tradeLabel);

        body.add(Box.createRigidArea(new Dimension(0, 8)));
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        actions.setOpaque(false);
        actions.setAlignmentX(0f);
        likeButton = RoundButton.ghost("Like");
        shareButton = RoundButton.ghost("Share");
        replyButton = RoundButton.ghost("Reply");
        tipButton = RoundButton.ghost("Tip ETH");
        reportButton = RoundButton.ghost("Report");
        likeButton.addActionListener(this);
        shareButton.addActionListener(this);
        replyButton.addActionListener(this);
        tipButton.addActionListener(this);
        reportButton.addActionListener(this);
        actions.add(likeButton);
        actions.add(shareButton);
        actions.add(replyButton);
        actions.add(tipButton);
        actions.add(reportButton);
        actions.setBorder(Theme.padding(0, 0, 0, 0));
        body.add(actions);

        tradeRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        tradeRow.setOpaque(false);
        tradeRow.setAlignmentX(0f);
        collectButton = RoundButton.primary("Collect");
        offerButton = RoundButton.secondary("Make offer");
        sellButton = RoundButton.secondary("Sell");
        collectButton.setBorder(Theme.padding(7, 16, 7, 16));
        offerButton.setBorder(Theme.padding(7, 16, 7, 16));
        sellButton.setBorder(Theme.padding(7, 16, 7, 16));
        collectButton.addActionListener(this);
        offerButton.addActionListener(this);
        sellButton.addActionListener(this);
        tradeRow.add(collectButton);
        tradeRow.add(offerButton);
        tradeRow.add(sellButton);
        tradeRow.setBorder(Theme.padding(2, 0, 6, 0));
        body.add(tradeRow);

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
        replyButton.setText("Reply  " + post.getReplyCount());
        if (post.getReplyCount() > 0) {
            Reply last = post.getReplies()[post.getReplyCount() - 1];
            replyLabel.setText(last.getAuthor().getDisplayName() + ": " + last.getText());
            replyLabel.setVisible(true);
        } else {
            replyLabel.setVisible(false);
        }
        boolean mine = post.getOwner() == system.getCurrentUser();
        if (post.isForSale()) {
            tradeLabel.setText("For sale  " + Wallet.round(post.getPrice()) + " ETH");
            tradeLabel.setForeground(Theme.ORANGE);
        } else if (post.isCollected()) {
            if (mine) {
                tradeLabel.setText("Collected by you");
            } else {
                tradeLabel.setText("Collected by " + post.getOwner().getDisplayName());
            }
            tradeLabel.setForeground(Theme.CYAN);
        } else {
            tradeLabel.setText("");
        }
        tradeLabel.setVisible(!tradeLabel.getText().equalsIgnoreCase(""));
        collectButton.setText("Collect  " + Wallet.round(post.getPrice()) + " ETH");
        collectButton.setVisible(post.isForSale() && !mine);
        offerButton.setVisible(!mine);
        sellButton.setVisible(mine && !post.isForSale());
        tradeRow.setVisible(!mine || !post.isForSale());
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

    private void collect() {
        double price = post.getPrice();
        try {
            system.collectPost(post);
            JOptionPane.showMessageDialog(frame, "You collected post #" + post.getId() + " for " + Wallet.round(price) + " ETH. It is now in your collected posts.", "Post collected", JOptionPane.INFORMATION_MESSAGE);
        } catch (InsufficientBalanceException ex) {
            JOptionPane.showMessageDialog(frame, ex.getMessage(), "Insufficient balance", JOptionPane.ERROR_MESSAGE);
        } catch (InvalidActionException ex) {
            JOptionPane.showMessageDialog(frame, ex.getMessage(), "Cannot collect", JOptionPane.ERROR_MESSAGE);
        } finally {
            frame.refreshScreen();
        }
    }

    private void offer() {
        String amount = JOptionPane.showInputDialog(frame, "Your offer in ETH for post #" + post.getId(), "Make offer", JOptionPane.PLAIN_MESSAGE);
        if (amount != null) {
            try {
                system.makeOffer(post, amount);
                JOptionPane.showMessageDialog(frame, "Offer of " + amount.trim() + " ETH sent to " + post.getOwner().getDisplayName() + ".", "Offer sent", JOptionPane.INFORMATION_MESSAGE);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "\"" + amount + "\" is not a number. Enter an amount like 0.02", "Invalid amount", JOptionPane.ERROR_MESSAGE);
            } catch (InsufficientBalanceException ex) {
                JOptionPane.showMessageDialog(frame, ex.getMessage(), "Insufficient balance", JOptionPane.ERROR_MESSAGE);
            } catch (InvalidActionException ex) {
                JOptionPane.showMessageDialog(frame, ex.getMessage(), "Cannot make offer", JOptionPane.ERROR_MESSAGE);
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(frame, ex.getMessage(), "Invalid offer", JOptionPane.ERROR_MESSAGE);
            } finally {
                frame.refreshScreen();
            }
        }
    }

    private void sell() {
        String price = JOptionPane.showInputDialog(frame, "Sale price in ETH for post #" + post.getId(), "Sell post", JOptionPane.PLAIN_MESSAGE);
        if (price != null) {
            try {
                system.listPost(post, price);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "\"" + price + "\" is not a number. Enter a price like 0.05", "Invalid price", JOptionPane.ERROR_MESSAGE);
            } catch (InvalidActionException ex) {
                JOptionPane.showMessageDialog(frame, ex.getMessage(), "Cannot sell", JOptionPane.ERROR_MESSAGE);
            } finally {
                frame.refreshScreen();
            }
        }
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == likeButton) {
            system.likePost(post);
        } else if (e.getSource() == shareButton) {
            system.sharePost(post);
        } else if (e.getSource() == replyButton) {
            String text = JOptionPane.showInputDialog(frame, "Write your reply", "Reply", JOptionPane.PLAIN_MESSAGE);
            if (text != null) {
                try {
                    system.replyToPost(post, text);
                } catch (InvalidActionException ex) {
                    JOptionPane.showMessageDialog(frame, ex.getMessage(), "Cannot reply", JOptionPane.ERROR_MESSAGE);
                } finally {
                    frame.updateBadge();
                }
            }
        } else if (e.getSource() == collectButton) {
            collect();
            return;
        } else if (e.getSource() == offerButton) {
            offer();
            return;
        } else if (e.getSource() == sellButton) {
            sell();
            return;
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
