package imutabl.ui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Box;
import javax.swing.JPanel;

import imutabl.model.ImutablSystem;
import imutabl.model.Payable;
import imutabl.model.Post;
import imutabl.model.Postable;
import imutabl.model.Reportable;
import imutabl.model.Tradable;
import imutabl.model.User;
import imutabl.model.Wallet;

public class FeedScreen extends Screen implements ActionListener {
    private RoundButton writeButton;
    private RoundButton postButton;
    private RoundButton walletButton;

    public FeedScreen(ImutablSystem system, MainFrame frame) {
        super(system, frame, true);
    }

    public String getTitle() {
        return "Home";
    }

    public void refresh() {
        clear();
        User user = system.getCurrentUser();
        addMain(header("Home", "Latest posts from everyone on Imutabl"), 18);

        RoundPanel composer = new RoundPanel(new BorderLayout(14, 0), Theme.SURFACE, Theme.BORDER, 22);
        composer.setBorder(Theme.padding(16, 18, 16, 18));
        composer.add(new Avatar(user, 42), BorderLayout.WEST);
        writeButton = RoundButton.secondary("What's on your mind, " + user.getDisplayName() + "?");
        writeButton.setHorizontalAlignment(RoundButton.LEFT);
        writeButton.setForeground(Theme.MUTED);
        writeButton.setFont(Theme.font(Font.PLAIN, 14));
        writeButton.setBorder(Theme.padding(11, 18, 11, 18));
        writeButton.addActionListener(this);
        composer.add(writeButton, BorderLayout.CENTER);
        postButton = RoundButton.primary("Post");
        postButton.addActionListener(this);
        composer.add(postButton, BorderLayout.EAST);
        addMain(composer, 16);

        Post[] posts = system.getPosts();
        for (int i = 0; i < posts.length; i++) {
            addMain(new PostCard(posts[i], system, frame), 12);
        }

        side.add(Box.createRigidArea(new Dimension(0, 66)));
        Wallet wallet = user.getWallet();
        RoundPanel walletCard = card();
        JPanel walletText = stack();
        walletText.add(Theme.label("Wallet balance", Font.BOLD, 13, Theme.MUTED));
        walletText.add(Box.createRigidArea(new Dimension(0, 8)));
        walletText.add(Theme.label(wallet.getBalance() + " ETH", Font.BOLD, 26, Theme.TEXT));
        walletText.add(Box.createRigidArea(new Dimension(0, 4)));
        walletText.add(Theme.label(wallet.getShortAddress(), Font.PLAIN, 13, Theme.MUTED));
        walletText.add(Box.createRigidArea(new Dimension(0, 14)));
        walletButton = RoundButton.secondary("Open wallet");
        walletButton.addActionListener(this);
        walletText.add(walletButton);
        walletCard.add(walletText, BorderLayout.CENTER);
        addSide(walletCard, 16);

        RoundPanel followCard = card();
        JPanel followList = stack();
        followList.add(Theme.label("Who to follow", Font.BOLD, 16, Theme.TEXT));
        followList.add(Box.createRigidArea(new Dimension(0, 6)));
        User[] suggestions = system.getSuggestions();
        for (int i = 0; i < suggestions.length; i++) {
            UserRow row = new UserRow(suggestions[i], system, frame, true);
            row.setAlignmentX(0f);
            followList.add(row);
        }
        if (suggestions.length == 0) {
            followList.add(Theme.label("You follow everyone already.", Font.PLAIN, 13, Theme.MUTED));
        }
        followCard.add(followList, BorderLayout.CENTER);
        addSide(followCard, 16);

        RoundPanel rulesCard = card();
        JPanel rules = stack();
        rules.add(Theme.label("Imutabl rules", Font.BOLD, 16, Theme.TEXT));
        rules.add(Box.createRigidArea(new Dimension(0, 10)));
        rules.add(Theme.label("Max post length: " + Postable.MAX_POST_LENGTH + " characters", Font.PLAIN, 13, Theme.SECONDARY));
        rules.add(Box.createRigidArea(new Dimension(0, 6)));
        rules.add(Theme.label("Reports before review: " + Reportable.MAX_REPORTS, Font.PLAIN, 13, Theme.SECONDARY));
        rules.add(Box.createRigidArea(new Dimension(0, 6)));
        rules.add(Theme.label("Minimum tip: " + Payable.MIN_AMOUNT + " ETH on " + Payable.NETWORK, Font.PLAIN, 13, Theme.SECONDARY));
        rules.add(Box.createRigidArea(new Dimension(0, 6)));
        rules.add(Theme.label("Minimum sale price: " + Tradable.MIN_PRICE + " ETH", Font.PLAIN, 13, Theme.SECONDARY));
        rulesCard.add(rules, BorderLayout.CENTER);
        addSide(rulesCard, 16);
        done();
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == walletButton) {
            frame.showScreen("Wallet");
        } else {
            frame.showScreen("Compose");
        }
    }
}
